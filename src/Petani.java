package src;

public class Petani extends User {
    private String lokasi_pertanian;

    public Petani(int id_user, String nama, String email, String password, String lokasi_pertanian) {
        super(id_user, nama, email, password, "Petani");
        this.lokasi_pertanian = lokasi_pertanian;
    }

    public String getLokasiPertanian() { return lokasi_pertanian; }
    public void setLokasiPertanian(String lokasi_pertanian) { this.lokasi_pertanian = lokasi_pertanian; }

    public void inputKondisiTanah(Lahan lahan, double N, double P, double K, double pH) {
        System.out.println("[Petani: " + nama + "] Menginput kondisi tanah pada " + lahan.getNamaLahan()
                + " -> N=" + N + ", P=" + P + ", K=" + K + ", pH=" + pH);
    }

    public void lihatRiwayat() {
        System.out.println("[Petani: " + nama + "] Menampilkan riwayat rekomendasi tanaman.");
    }
}
