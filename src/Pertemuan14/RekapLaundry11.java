package Pertemuan14;

import java.util.Scanner;

public class RekapLaundry11 {
  static String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
    static int[] hargaPerKg = {5000, 8000, 3000, 12000};
    static String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

    // Fungsi mengisi data berat cucian setiap layanan untuk setiap hari
    static void inputData(int[][] data) {
        try (Scanner input = new Scanner(System.in)) { // pakai try-with-resources
            for (int i = 0; i < data.length; i++) {
                System.out.println("Input berat cucian (kg) untuk layanan " + layanan[i] + ":");
                for (int j = 0; j < data[i].length; j++) {
                    System.out.print(hari[j] + " : ");
                    data[i][j] = input.nextInt();
                }
            }
        }
    } // <-- kurung kurawal ini sebelumnya hilang

    // Fungsi menampilkan seluruh data dalam bentuk tabel
    static void tampilTabel(int[][] data) {
        System.out.println("\n=============== REKAP BERAT CUCIAN (KG) ===============");
        System.out.printf("%-15s %-10s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%-8s", h);
        }
        System.out.println();
        System.out.println("-----------------------------------------------------");

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s %-10d", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-8d", data[i][j]);
            }
            System.out.println();
        }
        System.out.println("=====================================================");
    }

    // Fungsi mengembalikan total berat cucian satu layanan selama 6 hari
    static int totalPerLayanan(int[][] data, int idLayanan) {
        int total = 0;
        for (int j = 0; j < data[idLayanan].length; j++) {
            total += data[idLayanan][j];
        }
        return total;
    }

    // Fungsi menampilkan layanan dengan total berat cucian tertinggi
    static void layananTertinggi(int[][] data) {
        int idMax = 0;
        int maxBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < data.length; i++) {
            int total = totalPerLayanan(data, i);
            if (total > maxBerat) {
                maxBerat = total;
                idMax = i;
            }
        }
        System.out.println("Layanan dengan total berat tertinggi: " + layanan[idMax] + " (" + maxBerat + " kg)");
    }

    // Fungsi mengembalikan indeks hari dengan total cucian terbanyak
    static int hariTersibuk(int[][] data) {
        int idHariMax = 0;
        int maxBeratHari = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idHariMax = j;
            }
        }
        return idHariMax;
    }

    // Fungsi menghitung dan menampilkan pendapatan setiap layanan serta total pendapatan
    static void hitungPendapatan(int[][] data) {
        System.out.println("\n===== PENDAPATAN PER LAYANAN =====");
        int totalPendapatan = 0;
        for (int i = 0; i < data.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatan = beratLayanan * hargaPerKg[i];
            totalPendapatan += pendapatan;
            System.out.printf("%-15s Rp%,d (%d kg)\n", layanan[i], pendapatan, beratLayanan);
        }
        System.out.printf("Total Pendapatan Selama 6 Hari: Rp%,d\n", totalPendapatan);
    }

    // Main program
    public static void main(String[] args) {
        int[][] data = new int[4][6];

        inputData(data);
        tampilTabel(data);
        layananTertinggi(data);

        int idSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idSibuk]);

        hitungPendapatan(data);
    }
}