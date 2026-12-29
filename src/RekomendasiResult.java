package src;
public class RekomendasiResult {
    // Atribut sesuai Class Diagram dan kode pada Halaman 31
    private int id_rekomendasi;
    private int id_tanaman_pemenang;
    private double prob_pemenang;
    private double prob_alternatif;

    // Konstruktor 3 parameter sesuai pemanggilan di ProsesRekomendasi (Halaman 32)
    public RekomendasiResult(int id_rekomendasi, int id_tanaman_pemenang, double prob_pemenang) {
        this.id_rekomendasi = id_rekomendasi;
        this.id_tanaman_pemenang = id_tanaman_pemenang;
        this.prob_pemenang = prob_pemenang;
        this.prob_alternatif = 0.0;
    }

    // Method sesuai Class Diagram (Halaman 31) untuk menampilkan hasil ke layar
    public void tampilkanHasil() {
        System.out.println("=== HASIL REKOMENDASI TANAMAN PANGAN ===");
        System.out.println("ID Rekomendasi      : " + id_rekomendasi);
        System.out.println("ID Tanaman Pemenang : " + id_tanaman_pemenang);
        System.out.println("Probabilitas Utama  : " + (prob_pemenang * 100) + "%");
        System.out.println("Probabilitas Alt.   : " + (prob_alternatif * 100) + "%");
    }
    // Setter dan Getter tambahan untuk memudahkan akses dari kelas lain
    public void setProbAlternatif(double prob_alternatif) {
        this.prob_alternatif = prob_alternatif;
    }
    public int getIdRekomendasi() {
        return id_rekomendasi;
    }
    public int getIdTanamanPemenang() {
        return id_tanaman_pemenang;
    }
    public double getProbPemenang() {
        return prob_pemenang;
    }
    public double getProbAlternatif() {
        return prob_alternatif;
    }
}
