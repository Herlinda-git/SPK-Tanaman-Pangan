package src;

public class RekomendasiResult {
    private int id_rekomendasi;
    private int id_tanaman_pemenang;
    private double prob_pemenang;
    private double prob_alternatif;

    public RekomendasiResult(int id_rekomendasi, int id_tanaman_pemenang, double prob_pemenang) {
        this.id_rekomendasi = id_rekomendasi;
        this.id_tanaman_pemenang = id_tanaman_pemenang;
        this.prob_pemenang = prob_pemenang;
        this.prob_alternatif = 0.0;
    }

    public void tampilkanHasil() {
        System.out.println("=== HASIL REKOMENDASI TANAMAN PANGAN ===");
        System.out.println("ID Rekomendasi      : " + id_rekomendasi);
        System.out.println("ID Tanaman Pemenang : " + id_tanaman_pemenang);
        System.out.println("Probabilitas Utama  : " + String.format("%.2f%%", prob_pemenang * 100));
        System.out.println("Probabilitas Alt.   : " + String.format("%.2f%%", prob_alternatif * 100));
    }

    public void setProbAlternatif(double prob_alternatif) { this.prob_alternatif = prob_alternatif; }
    public int getIdRekomendasi() { return id_rekomendasi; }
    public int getIdTanamanPemenang() { return id_tanaman_pemenang; }
    public double getProbPemenang() { return prob_pemenang; }
    public double getProbAlternatif() { return prob_alternatif; }
}
