package src;

public class Tanaman {
    private int id_tanaman;
    private String nama_tanaman;
    private String deskripsi;
    private String syarat_tumbuh;

    public Tanaman(int id_tanaman, String nama_tanaman, String deskripsi, String syarat_tumbuh) {
        this.id_tanaman = id_tanaman;
        this.nama_tanaman = nama_tanaman;
        this.deskripsi = deskripsi;
        this.syarat_tumbuh = syarat_tumbuh;
    }

    public int getIdTanaman() { return id_tanaman; }
    public String getNama() { return nama_tanaman; }
    public String getDeskripsi() { return deskripsi; }
    public String getSyaratTumbuh() { return syarat_tumbuh; }
}
