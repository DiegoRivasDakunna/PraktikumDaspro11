package Pertemuan14;

public class pengunjungcafe11 {
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra");
        System.out.println();

        int total1Item = hitungTotalBelanja(15000);
        int total3Item = hitungTotalBelanja(15000, 20000, 12000);
        int total5Item = hitungTotalBelanja(15000, 20000, 22000, 12000, 10000);

        System.out.println("Total belanja (1 argumen): Rp" + total1Item);
        System.out.println("Total belanja (3 argumen): Rp" + total3Item);
        System.out.println("Total belanja (5 argumen): Rp" + total5Item);
    }
}