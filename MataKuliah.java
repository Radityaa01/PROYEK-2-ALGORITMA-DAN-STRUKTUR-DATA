public class MataKuliah {
    public String kode;
    public String nama;
    public int sks;
    public int semester;
    public String jenisSemester; 
    public StringList daftarPrasyarat;

    public MataKuliah(String kode, String nama, int sks, int semester, String jenisSemester) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
        this.jenisSemester = jenisSemester;
        this.daftarPrasyarat = new StringList();
    }
}