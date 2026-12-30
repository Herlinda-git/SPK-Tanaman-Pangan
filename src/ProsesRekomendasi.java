package src;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ProsesRekomendasi {

    public ProsesRekomendasi() {
    }

    public String prosesRekomendasi(
            Petani petani, Lahan lahan,
            List<DataLatih> dataset,
            double N, double P, double K,
            double pH, double kelembapan,
            double suhu, double curahHujan) {

        double[] parameter = {N, P, K, pH, kelembapan, suhu, curahHujan};
        for (double nilai : parameter) {
            if (Double.isNaN(nilai) || Double.isInfinite(nilai)) {
                return "Gagal: Parameter kondisi tanah harus berupa angka yang valid";
            }
        }

        if (pH < 0 || pH > 14) {
            return "Gagal: Nilai pH harus berada di antara 0 sampai 14";
        }

        if (N < 0 || P < 0 || K < 0 || kelembapan < 0 || kelembapan > 100
                || suhu < -10 || suhu > 60 || curahHujan < 0) {
            return "Gagal: Parameter unsur hara atau kondisi lahan tidak valid";
        }

        ModelNaiveBayes model = new ModelNaiveBayes(
                1, 0.0, 0.0, "N, P, K, pH, kelembapan, suhu, curah hujan"
        );
        if (!model.latihModel(dataset)) {
            return "Gagal: Data latih kosong atau tidak memadai";
        }

        double[] inputTanah = {N, P, K, pH, kelembapan, suhu, curahHujan};
        RekomendasiResult hasil = model.klasifikasi(inputTanah);
        if (hasil == null) {
            return "Gagal: Model tidak menghasilkan rekomendasi";
        }

        String namaTanaman = model.getNamaTanamanById(hasil.getIdTanamanPemenang());
        String tanggal = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        String ringkasan = "Lahan=" + lahan.getNamaLahan()
                + ", N=" + N + ", P=" + P + ", K=" + K + ", pH=" + pH
                + ", Kelembapan=" + kelembapan + ", Suhu=" + suhu + ", Curah Hujan=" + curahHujan;

        Riwayat riwayat = new Riwayat(
                1,
                petani.getIdUser(),
                tanggal,
                ringkasan,
                hasil.getIdTanamanPemenang()
        );
        riwayat.simpanRiwayat();

        return "Rekomendasi tanaman berhasil diproses: " + namaTanaman
                + " (Probabilitas: " + String.format("%.2f%%", hasil.getProbPemenang() * 100) + ")";
    }
}
