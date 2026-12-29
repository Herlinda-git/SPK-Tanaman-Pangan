package src;

public class Lahan {
    private int id_lahan;
    private int id_petani;
    private String nama;
    private String deskripsi;
    private double luas_lahan;

    // Konstruktor dengan parameter luas_lahan (double) sesuai Main.java
    public Lahan(int id_lahan, int id_petani, String nama, double luas_lahan) {
        this.id_lahan = id_lahan;
        this.id_petani = id_petani;
        this.nama = nama;
        this.luas_lahan = luas_lahan;
        this.deskripsi = "Lahan pertanian seluas " + luas_lahan + " Ha";
    }

    // Konstruktor tambahan jika memakai String deskripsi
    public Lahan(int id_lahan, int id_petani, String nama, String deskripsi) {
        this.id_lahan = id_lahan;
        this.id_petani = id_petani;
        this.nama = nama;
        this.deskripsi = deskripsi;
    }

    public int getIdLahan() { return id_lahan; }
    public int getIdPetani() { return id_petani; }
    public String getNama() { return nama; }
    public String getNamaLahan() { return nama; }
    public String getDeskripsi() { return deskripsi; }
    public double getLuasLahan() { return luas_lahan; }

    public void tampilkanInfoLahan() {
        System.out.println("Lahan [" + id_lahan + "]: " + nama + " (" + deskripsi + ")");
    }
}
