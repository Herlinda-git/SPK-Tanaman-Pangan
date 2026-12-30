package src;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Siapkan Dataset Latih Awal
        List<DataLatih> dataset = new ArrayList<>();
        dataset.add(new DataLatih(1, 1, 1, 95, 40, 40, 6.2, 84.0, 24.0, 245.0, "Padi"));
        dataset.add(new DataLatih(2, 1, 1, 80, 55, 45, 7.0, 76.0, 26.0, 200.0, "Padi"));
        dataset.add(new DataLatih(3, 1, 2, 70, 45, 35, 6.0, 62.0, 27.0, 105.0, "Jagung"));
        dataset.add(new DataLatih(4, 1, 2, 85, 55, 45, 6.8, 70.0, 29.0, 135.0, "Jagung"));
        dataset.add(new DataLatih(5, 1, 3, 35, 68, 52, 6.0, 52.0, 28.0, 75.0, "Kedelai"));
        dataset.add(new DataLatih(6, 1, 3, 48, 56, 46, 6.7, 60.0, 30.0, 95.0, "Kedelai"));

        // 1. TAHAP DAFTAR (REGISTER)
        System.out.println("=== [1] DAFTAR AKUN PETANI ===");
        System.out.print("Nama Lengkap : ");
        String nama = input.nextLine();
        System.out.print("Email        : ");
        String emailDaftar = input.nextLine().toLowerCase();
        System.out.print("Password     : ");
        String passDaftar = input.nextLine();
        System.out.print("Lokasi Lahan : ");
        String lokasi = input.nextLine();

        Petani petani = new Petani(1, nama, emailDaftar, passDaftar, lokasi);
        petani.register();

        // 2. TAHAP LOGIN (DIULANG SAMPAI BERHASIL)
        System.out.println("\n=== [2] LOGIN ===");
        while (true) {
            System.out.print("Email    : ");
            String emailLogin = input.nextLine().toLowerCase();
            System.out.print("Password : ");
            String passLogin = input.nextLine();

            if (petani.login(emailLogin, passLogin)) {
                System.out.println("Login BERHASIL! Selamat datang, " + petani.getNama() + ".\n");
                break;
            }
            System.out.println("Login GAGAL! Email/password salah, silakan coba lagi.\n");
        }

        // 3. TAHAP INPUT KONDISI TANAH
        Lahan lahan = new Lahan(1, petani.getIdUser(), "Lahan " + lokasi, 2.5);
        ProsesRekomendasi spk = new ProsesRekomendasi();

        while (true) {
            System.out.println("=== [3] INPUT KONDISI TANAH ===");
            double n, p, k, ph, lembap, suhu, hujan;
            try {
                System.out.print("Nitrogen (N)      : "); n = input.nextDouble();
                System.out.print("Fosfor (P)        : "); p = input.nextDouble();
                System.out.print("Kalium (K)        : "); k = input.nextDouble();
                System.out.print("pH Tanah (0-14)   : "); ph = input.nextDouble();
                System.out.print("Kelembapan (%)    : "); lembap = input.nextDouble();
                System.out.print("Suhu (C)          : "); suhu = input.nextDouble();
                System.out.print("Curah Hujan (mm)  : "); hujan = input.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka. Silakan coba lagi.\n");
                input.next();
                continue;
            }

            String hasil = spk.prosesRekomendasi(petani, lahan, dataset, n, p, k, ph, lembap, suhu, hujan);
            System.out.println("\nHASIL: " + hasil);

            System.out.print("\nUji kondisi tanah lagi? (y/n): ");
            if (!input.next().equalsIgnoreCase("y")) break;
            System.out.println();
        }

        System.out.println("=== SELESAI ===");
        input.close();
    }
}
