package Pertemuan14;

import java.util.Scanner;

public class TabungKerucut11 {
    // Mengembalikan luas lingkaran
    static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }

    // Mengembalikan volume tabung dengan memanggil luasLingkaran
    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }

    // Mengembalikan luas permukaan tabung: 2 * pi * r * (r + t)
    static double luasPermukaanTabung(double r, double t) {
        return 2 * Math.PI * r * (r + t);
    }

    // Mengembalikan volume kerucut dengan memanggil volumeTabung lalu dibagi 3
    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3.0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== MENU PERHITUNGAN TABUNG & KERUCUT ===");
            System.out.println("1. Luas Lingkaran");
            System.out.println("2. Volume Tabung");
            System.out.println("3. Luas Permukaan Tabung");
            System.out.println("4. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-4): ");
            pilihan = input.nextInt();

            if (pilihan == 0) {
                System.out.println("Program selesai. Terima kasih!");
                break;
            }

            if (pilihan < 1 || pilihan > 4) {
                System.out.println("Pilihan tidak valid! Silakan pilih menu 0-4.");
                continue;
            }

            System.out.print("Masukkan jari-jari (r): ");
            double r = input.nextDouble();
            double t = 0;

            // Tinggi hanya diminta jika memilih menu 2, 3, atau 4
            if (pilihan != 1) {
                System.out.print("Masukkan tinggi (t): ");
                t = input.nextDouble();
            }

            switch (pilihan) {
                case 1:
                    System.out.printf("Luas Lingkaran = %.2f\n", luasLingkaran(r));
                    break;
                case 2:
                    System.out.printf("Volume Tabung = %.2f\n", volumeTabung(r, t));
                    break;
                case 3:
                    System.out.printf("Luas Permukaan Tabung = %.2f\n", luasPermukaanTabung(r, t));
                    break;
                case 4:
                    System.out.printf("Volume Kerucut = %.2f\n", volumeKerucut(r, t));
                    break;
            }
        } while (pilihan != 0);

        input.close();
    }
}
