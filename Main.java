import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            CourseGraph graph = RekomendasiEngine.buildGraphFromCSV("matakuliah.csv", "prasyarat.csv");

            Scanner scanner = new Scanner(System.in);
            System.out.println("=== SISTEM REKOMENDASI MATA KULIAH ===");
            System.out.println("1. Jalankan semua file contoh (mhs_01.txt, mhs_02.txt, mhs_03.txt)");
            System.out.println("2. Input nama file mahasiswa secara manual");
            System.out.print("Pilih menu (1/2): ");
            String pilihan = scanner.nextLine().trim();

            if (pilihan.equals("1")) {
                RekomendasiEngine.generateRekomendasi(graph, "mhs_01.txt");
                RekomendasiEngine.generateRekomendasi(graph, "mhs_02.txt");
                RekomendasiEngine.generateRekomendasi(graph, "mhs_03.txt");
            } else if (pilihan.equals("2")) {
                System.out.print("Masukkan nama file (contoh: mhs_01.txt): ");
                String namaFile = scanner.nextLine().trim();
                RekomendasiEngine.generateRekomendasi(graph, namaFile);
            } else {
                System.out.println("Pilihan tidak valid.");
            }

            scanner.close();
        } catch (IOException e) {
            System.err.println("Terjadi kesalahan saat membaca file: " + e.getMessage());
            System.err.println("Pastikan file matakuliah.csv, prasyarat.csv, dan mhs_xx.txt berada di folder yang sama.");
        }
    }
}