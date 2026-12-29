package src;

public class Riwayat {
    private int id_riwayat;
    private int id_petani;
    private String tanggal;
    private String ringkasan_kondisi_tanah;
    private int id_tanaman_rekomendasi;

    public Riwayat(int id_riwayat, int id_petani, String tanggal,
                   String ringkasan_kondisi_tanah, int id_tanaman_rekomendasi) {
        this.id_riwayat = id_riwayat;
        this.id_petani = id_petani;
        this.tanggal = tanggal;
        this.ringkasan_kondisi_tanah = ringkasan_kondisi_tanah;
        this.id_tanaman_rekomendasi = id_tanaman_rekomendasi;
    }

    public int getIdRiwayat() { return id_riwayat; }
    public int getIdPetani() { return id_petani; }
    public String getTanggal() { return tanggal; }
    public String getRingkasanKondisiTanah() { return ringkasan_kondisi_tanah; }
    public int getIdTanamanRekomendasi() { return id_tanaman_rekomendasi; }

    public void simpanRiwayat() {
        System.out.println("[Riwayat] Tersimpan (ID: " + id_riwayat + ", Tanggal: " + tanggal
                + ", Kondisi: " + ringkasan_kondisi_tanah + ")");
    }

    public void tampilkanRiwayat() {
        System.out.println("Riwayat #" + id_riwayat + " | " + tanggal + " | "
                + ringkasan_kondisi_tanah + " -> ID Tanaman: " + id_tanaman_rekomendasi);
    }
}
