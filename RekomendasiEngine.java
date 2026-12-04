import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class RekomendasiEngine {

    public static CourseGraph buildGraphFromCSV(String fileMatkul, String filePrasyarat) throws IOException {
        CourseGraph graph = new CourseGraph();

        try (BufferedReader br = new BufferedReader(new FileReader(fileMatkul))) {
            String line = br.readLine(); 
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(";");
                String kode = parts[0].trim();
                String nama = parts[1].trim();
                int sks = Integer.parseInt(parts[2].trim());
                int semester = Integer.parseInt(parts[3].trim());
                String jenisSemester = parts[4].trim();

                graph.addVertex(new MataKuliah(kode, nama, sks, semester, jenisSemester));
            }
        }

        try (BufferedReader br = new BufferedReader(new FileReader(filePrasyarat))) {
            String line = br.readLine(); 
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(";");
                String prasyarat = parts[0].trim();
                String matakuliah = parts[1].trim();

                graph.addPrerequisiteEdge(prasyarat, matakuliah);
            }
        }

        return graph;
    }

    public static void generateRekomendasi(CourseGraph graph, String fileMahasiswa) throws IOException {
        String semesterBerikutnya = "";
        StringList mkLulus = new StringList();

        try (BufferedReader br = new BufferedReader(new FileReader(fileMahasiswa))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.startsWith("semester_berikutnya=")) {
                    semesterBerikutnya = line.split("=")[1].trim();
                } else if (line.startsWith("lulus=")) {
                    String[] daftarKode = line.split("=")[1].split(",");
                    for (String kode : daftarKode) {
                        mkLulus.add(kode.trim());
                    }
                }
            }
        }

        System.out.println("==============================================");
        System.out.println("Hasil Rekomendasi untuk: " + fileMahasiswa + " (Semester: " + semesterBerikutnya + ")");
        System.out.println("==============================================");
        System.out.println("Daftar MK yang bisa diambil:");

        int nomor = 1;
        CourseGraph.VertexNode current = graph.head;

        while (current != null) {
            MataKuliah mk = current.mk;
            boolean sudahLulus = mkLulus.contains(mk.kode);
            boolean sesuaiSemester = mk.jenisSemester.equalsIgnoreCase(semesterBerikutnya)
                    || mk.jenisSemester.equalsIgnoreCase("Keduanya");

            if (!sudahLulus && sesuaiSemester) {
                StringList kurang = cekPrasyaratKurang(mk, mkLulus);
                if (kurang.isEmpty()) {
                    System.out.println(nomor + ". " + mk.kode);
                    System.out.println("   " + mk.nama);
                    System.out.println("   " + mk.sks + " SKS");
                    nomor++;
                }
            }
            current = current.next;
        }

        System.out.println("\nDaftar MK yang belum bisa diambil semester depan:");
        current = graph.head;
        boolean adaYangBelumBisa = false;

        while (current != null) {
            MataKuliah mk = current.mk;
            boolean sudahLulus = mkLulus.contains(mk.kode);
            boolean sesuaiSemester = mk.jenisSemester.equalsIgnoreCase(semesterBerikutnya)
                    || mk.jenisSemester.equalsIgnoreCase("Keduanya");

            if (!sudahLulus && sesuaiSemester) {
                StringList kurang = cekPrasyaratKurang(mk, mkLulus);
                if (!kurang.isEmpty()) {
                    System.out.println(mk.kode + ": belum lulus " + kurang.joinWithComma());
                    adaYangBelumBisa = true;
                }
            }
            current = current.next;
        }

        if (!adaYangBelumBisa) {
            System.out.println("- Tidak ada (semua MK yang ditawarkan memenuhi syarat)");
        }
        System.out.println();
    }

    private static StringList cekPrasyaratKurang(MataKuliah mk, StringList mkLulus) {
        StringList kurang = new StringList();
        StringList.Node praNode = mk.daftarPrasyarat.head;
        while (praNode != null) {
            if (!mkLulus.contains(praNode.data)) {
                kurang.add(praNode.data);
            }
            praNode = praNode.next;
        }
        return kurang;
    }
}