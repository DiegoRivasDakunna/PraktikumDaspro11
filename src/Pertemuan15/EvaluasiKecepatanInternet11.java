package Pertemuan15;
import java.util.Scanner;

public class EvaluasiKecepatanInternet11 {
    // FUNCTION hitungRataRata(kecepatan[], gagal) -> returns double
    public static double hitungRataRata(double[] kecepatan, int gagal) {
        int i = 0;
        double total = 0.0;
        int berhasil;
        double rata;

        if (gagal == 5) {
            rata = 0.0;
        } else {
            while (i < 5) {
                total = total + kecepatan[i];
                i = i + 1;
            }
            berhasil = 5 - gagal;
            rata = total / berhasil;
        }

        return rata;
    }

    // FUNCTION tentukanStatus(rata) -> returns String
    public static String tentukanStatus(double rata) {
        String status;

        if (rata >= 20) {
            status = "LAYAK";
        } else {
            status = "TIDAK LAYAK";
        }

        return status;
    }

    // MAIN
    public static void main(String[] args) {
        Scanner diego = new Scanner(System.in);

        // Deklarasi variabel & tipe data sesuai Preparation
        double[] kecepatan = new double[5];
        int i = 0;
        int gagal = 0;
        double rataRata;
        String status;

        // Loop input 5 data dan hitung jumlah uji gagal (nilai 0)
        while (i < 5) {
            System.out.print("Masukkan kecepatan uji ke-" + (i + 1) + " (Mbps): ");
            kecepatan[i] = diego.nextDouble();

            if (kecepatan[i] == 0) {
                gagal = gagal + 1;
            }

            i = i + 1;
        }

        // Pemanggilan function dari main
        rataRata = hitungRataRata(kecepatan, gagal);
        status = tentukanStatus(rataRata);

        // Output hasil
        System.out.println("Rata-rata kecepatan berhasil: " + rataRata);
        System.out.println("Status: " + status);

        diego.close();
    }
}

