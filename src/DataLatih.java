package src;

public class DataLatih {
    private int id_datalatihan;
    private int id_lahan;
    private int id_tanaman;

    private double fitur_N;
    private double fitur_P;
    private double fitur_K;
    private double fitur_pH;
    private double fitur_kelembapan;
    private double fitur_suhu;
    private double fitur_curah_hujan;

    private String label_kelas;

    public DataLatih(int id_datalatihan, int id_lahan, int id_tanaman,
                     double fitur_N, double fitur_P, double fitur_K,
                     double fitur_pH, double fitur_kelembapan,
                     double fitur_suhu, double fitur_curah_hujan,
                     String label_kelas) {
        this.id_datalatihan = id_datalatihan;
        this.id_lahan = id_lahan;
        this.id_tanaman = id_tanaman;
        this.fitur_N = fitur_N;
        this.fitur_P = fitur_P;
        this.fitur_K = fitur_K;
        this.fitur_pH = fitur_pH;
        this.fitur_kelembapan = fitur_kelembapan;
        this.fitur_suhu = fitur_suhu;
        this.fitur_curah_hujan = fitur_curah_hujan;
        this.label_kelas = label_kelas;
    }

    public int getIdDatalatihan() { return id_datalatihan; }
    public int getIdLahan() { return id_lahan; }
    public int getIdTanaman() { return id_tanaman; }
    public String getLabelKelas() { return label_kelas; }

    public double getFiturN() { return fitur_N; }
    public double getFiturP() { return fitur_P; }
    public double getFiturK() { return fitur_K; }
    public double getFiturPH() { return fitur_pH; }
    public double getFiturKelembapan() { return fitur_kelembapan; }
    public double getFiturSuhu() { return fitur_suhu; }
    public double getFiturCurahHujan() { return fitur_curah_hujan; }

    // Mengembalikan ke-7 fitur dalam array untuk perhitungan Naive Bayes
    public double[] getFiturArray() {
        return new double[]{
            fitur_N, fitur_P, fitur_K, fitur_pH,
            fitur_kelembapan, fitur_suhu, fitur_curah_hujan
        };
    }
}
