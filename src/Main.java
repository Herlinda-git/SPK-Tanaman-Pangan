package src;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println("     PENGUJIAN SISTEM SPK PEMILIHAN TANAMAN PANGAN (NAIVE BAYES)         ");
        System.out.println("=========================================================================\n");

        // 1. Inisialisasi Aktor & Entitas
        Petani petani = new Petani(1, "Budi Santoso", "budi@farm.com", "password123", "Bogor");
        Admin admin = new Admin(2, "Siti Aminah", "siti@admin.com", "admin123");
        Lahan lahan = new Lahan(1, petani.getIdUser(), "Lahan Sawah A", 2.5);

        // 2. Uji Fitur Admin
        System.out.println("--- [1] PENGUJIAN FITUR ADMIN ---");
        admin.kelolaUser("Verifikasi Akun", petani);

        List<Tanaman> daftarTanaman = new ArrayList<>();
        Tanaman padi = new Tanaman(1, "Padi", "Tanaman pangan pokok lahan basah", "pH 5.5-7.0, Curah hujan tinggi");
        Tanaman jagung = new Tanaman(2, "Jagung", "Tanaman palawija lahan kering/sedang", "pH 5.8-7.0, Suhu 25-30C");
        Tanaman kedelai = new Tanaman(3, "Kedelai", "Tanaman kacang-kacangan sumber protein", "pH 6.0-6.8, Kelembapan sedang");

        admin.kelolaTanaman(daftarTanaman, padi);
        admin.kelolaTanaman(daftarTanaman, jagung);
        admin.kelolaTanaman(daftarTanaman, kedelai);

        List<DataLatih> dataset = new ArrayList<>();
        admin.kelolaDataLatih(dataset, new DataLatih(1, lahan.getIdLahan(), padi.getIdTanaman(), 90, 42, 43, 6.5, 82.0, 25.0, 230.0, "Padi"));
        admin.kelolaDataLatih(dataset, new DataLatih(2, lahan.getIdLahan(), padi.getIdTanaman(), 85, 58, 41, 7.0, 80.3, 24.5, 226.0, "Padi"));
        admin.kelolaDataLatih(dataset, new DataLatih(3, lahan.getIdLahan(), jagung.getIdTanaman(), 78, 48, 38, 6.4, 65.0, 27.5, 110.0, "Jagung"));
        admin.kelolaDataLatih(dataset, new DataLatih(4, lahan.getIdLahan(), jagung.getIdTanaman(), 82, 45, 40, 6.6, 68.0, 28.0, 105.0, "Jagung"));
        admin.kelolaDataLatih(dataset, new DataLatih(5, lahan.getIdLahan(), kedelai.getIdTanaman(), 40, 60, 50, 6.2, 55.0, 29.0, 85.0, "Kedelai"));
        admin.kelolaDataLatih(dataset, new DataLatih(6, lahan.getIdLahan(), kedelai.getIdTanaman(), 45, 55, 48, 6.5, 58.0, 28.5, 90.0, "Kedelai"));

        ModelNaiveBayes model = new ModelNaiveBayes(1, 0.0, 0.0, "N, P, K, pH, kelembapan, suhu, curah hujan");
        admin.latihModel(model, dataset);

        // 3. Uji Black-Box & White-Box Login
        System.out.println("\n--- [2] PENGUJIAN LOGIN (BLACK-BOX & WHITE-BOX) ---");
        cetakStatus("BB-04 / Path 1", "Input kosong ditolak", !petani.login("", ""));
        cetakStatus("BB-05 (Temuan)", "Format email tanpa @ belum tervalidasi", !petani.login("budifarmcom", "password123"));
        cetakStatus("BB-01 / Path 5", "Login Petani valid", petani.login("budi@farm.com", "password123"));
        cetakStatus("BB-02 / Path 5", "Login Admin valid", admin.login("siti@admin.com", "admin123"));
        cetakStatus("BB-03 / Path 4", "Password salah ditolak", !petani.login("budi@farm.com", "salah123"));

        // 4. Uji Petani, ProsesRekomendasi & RekomendasiResult
        System.out.println("\n--- [3] PENGUJIAN PROSES REKOMENDASI & VALIDASI CABANG ---");
        lahan.tampilkanInfoLahan();
        petani.inputKondisiTanah(lahan, 88, 45, 42, 6.6);

        ProsesRekomendasi spk = new ProsesRekomendasi();

        // Cabang A: pH tidak valid (< 0 atau > 14)
        String ujiA = spk.prosesRekomendasi(petani, lahan, dataset, 80, 40, 40, -2.0, 75, 28, 200);
        cetakStatus("Cabang A / BB-08", "Validasi pH negatif (-2.0) ditolak", ujiA.startsWith("Gagal: Nilai pH"));

        // Cabang B: Parameter hara negatif / kelembapan > 100
        String ujiB = spk.prosesRekomendasi(petani, lahan, dataset, -10, 40, 40, 6.5, 110, 28, 200);
        cetakStatus("Cabang B / BB-08", "Validasi parameter negatif ditolak", ujiB.startsWith("Gagal: Parameter"));

        // Cabang C: Dataset kosong
        String ujiC = spk.prosesRekomendasi(petani, lahan, new ArrayList<>(), 80, 40, 40, 6.5, 75, 28, 200);
        cetakStatus("Cabang C / BB-11", "Validasi dataset kosong ditolak", ujiC.startsWith("Gagal: Data latih"));

        // Cabang D: Normal Flow
        String ujiD = spk.prosesRekomendasi(petani, lahan, dataset, 88, 45, 42, 6.6, 81, 25, 228);
        System.out.println("Hasil Akhir SPK    : " + ujiD);
        cetakStatus("Cabang D / BB-06", "Klasifikasi Naive Bayes & simpan riwayat", ujiD.startsWith("Rekomendasi tanaman berhasil"));

        // 5. Menampilkan Output Detail dari RekomendasiResult
        System.out.println("\n--- [4] TAMPILAN OUTPUT DETAIL (RekomendasiResult) ---");
        double[] sampelTanah = {88, 45, 42, 6.6, 81, 25, 228};
        RekomendasiResult hasilDetail = model.klasifikasi(sampelTanah);
        if (hasilDetail != null) {
            hasilDetail.tampilkanHasil();
        }

        petani.lihatRiwayat();
    }

    private static void cetakStatus(String kode, String keterangan, boolean lulus) {
        System.out.printf("%-18s | %-42s | %s%n", kode, keterangan, lulus ? "[PASS]" : "[FAIL]");
    }
}
