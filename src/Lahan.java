public class Lahan {
    private int id_lahan;
    private int id_petani;
    private String nama;
    private String deskripsi;

    public Lahan(int id_lahan, int id_petani, String nama, String deskripsi) {
        this.id_lahan = id_lahan;
        this.id_petani = id_petani;
        this.nama = nama;
        this.deskripsi = deskripsi;
    }

    public int getIdLahan() { return id_lahan; }
    public String getNama() { return nama; }
}
