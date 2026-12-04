package Pertemuan14;

import java.util.Scanner;

public class BankSamoah11 {
    // a. Menerima parameter n, menerima input berat satuan, dan mengembalikan array double[]
    static double[] inputSatuan(int n, Scanner sc) {
        double[] satuan = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat satuan nasabah ke-" + (i + 1) + " (kg): ");
            satuan[i] = sc.nextDouble();
        }
        return satuan;
    }

    // b. Menampilkan berat satuan setiap nasabah
    static void tampilSatuan(double[] satuan) {
        System.out.println("\n=== DAFTAR SATUAN NASABAH ===");
        for (int i = 0; i < satuan.length; i++) {
            System.out.printf("Nasabah ke-%d: %.2f kg\n", (i + 1), satuan[i]);
        }
    }

    // c. Menghitung dan mengembalikan total berat satuan seluruh nasabah
    static double totalSatuan(double[] satuan) {
        double total = 0;
        for (int i = 0; i < satuan.length; i++) {
            total += satuan[i];
        }
        return total;
    }

    // d. Menghasilkan nilai dalam rupiah berdasarkan berat satuan dan harga per kg
    static double hitungGaji(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    // e. Mengembalikan indeks nasabah dengan satuan terberat
    static int nasabahTerberat(double[] satuan) {
        int indeksMax = 0;
        for (int i = 1; i < satuan.length; i++) {
            if (satuan[i] > satuan[indeksMax]) {
                indeksMax = i;
            }
        }
        return indeksMax;
    }

    // f. Fungsi main
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {   // <-- try-with-resources (otomatis close)
            double hargaPerKg = 5000.0;

            System.out.print("Masukkan jumlah nasabah (N): ");
            int n = sc.nextInt();

            if (n <= 0) {
                System.out.println("Jumlah nasabah harus lebih dari 0.");
                return;
            }

            // Memanggil fungsi input dan tampil satuan
            double[] dataSatuan = inputSatuan(n, sc);   // <-- Scanner diteruskan
            tampilSatuan(dataSatuan);

            // Menampilkan total berat satuan
            double totalBerat = totalSatuan(dataSatuan);
            System.out.printf("\nTotal berat satuan seluruh nasabah: %.2f kg\n", totalBerat);

            // Menampilkan gaji setiap nasabah
            System.out.println("\n=== GAJI SETIAP NASABAH (Rp5.000/kg) ===");
            for (int i = 0; i < dataSatuan.length; i++) {
                double gaji = hitungGaji(dataSatuan[i], hargaPerKg);
                System.out.printf("Nasabah ke-%d: Rp%,.0f\n", (i + 1), gaji);
            }

            // Menampilkan nasabah dengan satuan terberat
            int idxTerberat = nasabahTerberat(dataSatuan);
            System.out.printf("\nNasabah dengan satuan terberat: Nasabah ke-%d (%.2f kg)\n",
                    (idxTerberat + 1), dataSatuan[idxTerberat]);
        } // Scanner otomatis ditutup di sini
    }
}