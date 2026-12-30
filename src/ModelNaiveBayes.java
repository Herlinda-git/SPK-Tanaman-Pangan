package src;

import java.util.*;

public class ModelNaiveBayes {
    private int id_model;
    private double prior_prob;
    private double likelihood_prob;
    private String fitur_definisi;

    private Map<String, Double> mapPrior = new HashMap<>();
    private Map<String, double[]> mapMean = new HashMap<>();
    private Map<String, double[]> mapVariance = new HashMap<>();
    private Map<String, Integer> mapIdTanaman = new HashMap<>();

    public ModelNaiveBayes(int id_model, double prior_prob,
                           double likelihood_prob, String fitur_definisi) {
        this.id_model = id_model;
        this.prior_prob = prior_prob;
        this.likelihood_prob = likelihood_prob;
        this.fitur_definisi = fitur_definisi;
    }

    public boolean latihModel(List<DataLatih> dataset) {
        if (dataset == null || dataset.size() < 2) {
            return false;
        }

        Map<String, List<DataLatih>> kelompokKelas = new HashMap<>();
        for (DataLatih d : dataset) {
            kelompokKelas.computeIfAbsent(d.getLabelKelas(), k -> new ArrayList<>()).add(d);
            mapIdTanaman.put(d.getLabelKelas(), d.getIdTanaman());
        }

        int totalData = dataset.size();
        int jumlahFitur = 7;

        for (Map.Entry<String, List<DataLatih>> entry : kelompokKelas.entrySet()) {
            String kelas = entry.getKey();
            List<DataLatih> dataKelas = entry.getValue();

            double prior = (double) dataKelas.size() / totalData;
            mapPrior.put(kelas, prior);

            double[] mean = new double[jumlahFitur];
            for (DataLatih d : dataKelas) {
                double[] fitur = d.getFiturArray();
                for (int i = 0; i < jumlahFitur; i++) {
                    mean[i] += fitur[i];
                }
            }
            for (int i = 0; i < jumlahFitur; i++) {
                mean[i] /= dataKelas.size();
            }

            double[] variance = new double[jumlahFitur];
            for (DataLatih d : dataKelas) {
                double[] fitur = d.getFiturArray();
                for (int i = 0; i < jumlahFitur; i++) {
                    variance[i] += Math.pow(fitur[i] - mean[i], 2);
                }
            }
            for (int i = 0; i < jumlahFitur; i++) {
                variance[i] = (variance[i] / dataKelas.size()) + 1e-6;
            }

            mapMean.put(kelas, mean);
            mapVariance.put(kelas, variance);
        }

        this.prior_prob = 1.0 / kelompokKelas.size();
        return true;
    }

    private double hitungGaussian(double x, double mean, double variance) {
        double eksponen = Math.exp(-Math.pow(x - mean, 2) / (2 * variance));
        return (1.0 / Math.sqrt(2 * Math.PI * variance)) * eksponen;
    }

    public RekomendasiResult klasifikasi(double[] inputFitur) {
        if (mapPrior.isEmpty()) {
            return null;
        }

        String tanamanTerbaik = null;
        double skorTertinggi = -1.0;
        double totalPosterior = 0.0;

        for (String kelas : mapPrior.keySet()) {
            double prior = mapPrior.get(kelas);
            double[] mean = mapMean.get(kelas);
            double[] variance = mapVariance.get(kelas);

            double likelihood = 1.0;
            for (int i = 0; i < inputFitur.length; i++) {
                likelihood *= hitungGaussian(inputFitur[i], mean[i], variance[i]);
            }

            double posterior = prior * likelihood;
            totalPosterior += posterior;

            if (posterior > skorTertinggi) {
                skorTertinggi = posterior;
                tanamanTerbaik = kelas;
                this.likelihood_prob = likelihood;
            }
        }

        double probPemenang = (totalPosterior > 0) ? (skorTertinggi / totalPosterior) : 0.0;
        int idTanamanPemenang = mapIdTanaman.getOrDefault(tanamanTerbaik, 0);

        return new RekomendasiResult(1, idTanamanPemenang, probPemenang);
    }

    public String getNamaTanamanById(int idTanaman) {
        for (Map.Entry<String, Integer> entry : mapIdTanaman.entrySet()) {
            if (entry.getValue() == idTanaman) {
                return entry.getKey();
            }
        }
        return "Tidak Diketahui";
    }
}
