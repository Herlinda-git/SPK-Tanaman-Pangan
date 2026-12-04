public class Tanaman {
    private int id_tanaman;
    private String nama;
    private String deskripsi;

    public Tanaman(int id_tanaman, String nama, String deskripsi) {
        this.id_tanaman = id_tanaman;
        this.nama = nama;
        this.deskripsi = deskripsi;
    }

    public int getIdTanaman() {
        return id_tanaman;
    }

    public String getNama() {
        return nama;
    }

    public String getDeskripsi() {
        return deskripsi;
    }
}
