package Pertemuan15;

import java.util.Scanner;

public class RekapJamKerjaPegawai11 {
    // Function 1: Mencari jam kerja terbanyak dalam sehari untuk satu pegawai
    public static int cariJamTerbanyak(int[] jamPegawai) {
        int maxJam = jamPegawai[0];
        for (int k = 1; k < 5; k++) {
            if (jamPegawai[k] > maxJam) {
                maxJam = jamPegawai[k];
            }
        }
        return maxJam;
    }

    // Function 2: Menentukan status lembur berdasarkan total jam kerja
    public static String tentukanStatusLembur(int totalJam) {
        String status;
        if (totalJam > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }
        return status;
    }

    // Program Utama (Main)
    public static void main(String[] args) {
        Scanner Diego = new Scanner(System.in);

        // Deklarasi variabel sesuai simbol Preparation pada flowchart
        int jumlahPegawai;
        System.out.print("Masukkan jumlah pegawai: ");
        jumlahPegawai = Diego.nextInt();
        Diego.nextLine(); // Membersihkan newline

        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];
        int[] totalPerHari = new int[5]; // Otomatis terinisialisasi 0 di Java

        int totalJamPegawai, jamTerbanyak, maxTotalHari, hariTertinggi;
        String status;

        // Perulangan untuk setiap pegawai
        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("\nMasukkan nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = Diego.nextLine();

            totalJamPegawai = 0;

            // Perulangan input & validasi jam kerja selama 5 hari
            for (int j = 0; j < 5; j++) {
                while (true) {
                    System.out.print("Masukkan jam kerja hari ke-" + (j + 1) + " (0-12): ");
                    jamKerja[i][j] = Diego.nextInt();

                    if (jamKerja[i][j] >= 0 && jamKerja[i][j] <= 12) {
                        break; // Input valid, keluar dari loop validasi
                    } else {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                }

                totalJamPegawai += jamKerja[i][j];
                totalPerHari[j] += jamKerja[i][j];
            }
            Diego.nextLine(); // Membersihkan newline setelah input angka

            // Pemanggilan kedua function dari main
            jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            status = tentukanStatusLembur(totalJamPegawai);

            // Output hasil per pegawai
            System.out.println("Nama: " + nama[i]);
            System.out.println("Jam kerja terbanyak dalam sehari: " + jamTerbanyak);
            System.out.println("Status: " + status);
        }

        // Menampilkan total jam per hari dan mencari hari dengan total tertinggi
        System.out.println("\n--- Rekap Total Jam Kerja Per Hari ---");
        maxTotalHari = totalPerHari[0];
        hariTertinggi = 1;

        for (int j = 0; j < 5; j++) {
            System.out.println("Hari ke-" + (j + 1) + ": " + totalPerHari[j]);
            if (totalPerHari[j] > maxTotalHari) {
                maxTotalHari = totalPerHari[j];
                hariTertinggi = j + 1;
            }
        }

        System.out.println("Hari dengan total jam kerja tertinggi: Hari " + hariTertinggi);

        Diego.close();
    }
}
