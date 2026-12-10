package Pertemuan15;

import java.util.Scanner;

public class RekapNilaiMahasiswa11 {
    // Function 1: Menghitung Nilai Akhir (NA)
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataRataTugas) {
        double na = 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataRataTugas;
        return na;
    }

    // Function 2: Menentukan status kelulusan berdasarkan NA
    public static String tentukanStatus(double na) {
        String status;
        if (na > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }

    // Program Utama (Main)
    public static void main(String[] args) {
        Scanner Diego = new Scanner(System.in);

        String nama;
        double kuis, uts, uas, rataRataTugas, na, totalTugas;
        double[] tugas = new double[5];
        String status;
        char jawab;
        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;

        do {
            System.out.print("\nMasukkan nama mahasiswa: ");
            nama = Diego.nextLine();

            // Input & validasi nilai Kuis
            do {
                System.out.print("Masukkan nilai Kuis (0-100): ");
                kuis = Diego.nextDouble();
                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (kuis < 0 || kuis > 100);

            // Input & validasi nilai UTS
            do {
                System.out.print("Masukkan nilai UTS (0-100): ");
                uts = Diego.nextDouble();
                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uts < 0 || uts > 100);

            // Input & validasi nilai UAS
            do {
                System.out.print("Masukkan nilai UAS (0-100): ");
                uas = Diego.nextDouble();
                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uas < 0 || uas > 100);

            // Input & validasi 5 nilai Tugas
            totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                do {
                    System.out.print("Masukkan nilai Tugas ke-" + (i + 1) + " (0-100): ");
                    tugas[i] = Diego.nextDouble();
                    if (tugas[i] < 0 || tugas[i] > 100) {
                        System.out.println("Nilai tidak valid, ulangi!");
                    }
                } while (tugas[i] < 0 || tugas[i] > 100);
                totalTugas += tugas[i];
            }

            // Hitung rata-rata tugas dan panggil kedua function
            rataRataTugas = totalTugas / 5;
            na = hitungNilaiAkhir(kuis, uts, uas, rataRataTugas);
            status = tentukanStatus(na);

            // Tampilkan hasil per mahasiswa
            System.out.println("Nama: " + nama);
            System.out.println("Nilai Akhir: " + na);
            System.out.println("Status: " + status);

            // Update penghitung rekap kelas
            jumlahMahasiswa++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            // Konfirmasi tambah mahasiswa
            do {
                System.out.print("Tambah mahasiswa? (y/t): ");
                jawab = Diego.next().charAt(0);
            } while (jawab != 'y' && jawab != 'Y' && jawab != 't' && jawab != 'T');

            Diego.nextLine(); // Membersihkan sisa newline sebelum input nama berikutnya

        } while (jawab == 'y' || jawab == 'Y');

        // Rekap akhir
        System.out.println("\n--- Rekap Akhir ---");
        System.out.println("Jumlah mahasiswa: " + jumlahMahasiswa);
        System.out.println("Jumlah lulus: " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);

        Diego.close();
    }
}
