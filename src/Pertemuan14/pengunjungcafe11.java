package Pertemuan14;

public class pengunjungcafe11 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    // Uji 3a: varargs diletakkan sebelum parameter biasa -> Compile error: varargs parameter must be the last parameter
    // static void daftarPengunjungSalahUrutan(String... namaPengunjung, int nomorMeja) {
    // }

    // Uji 3b: lebih dari satu parameter varargs -> Compile error: varargs parameter must be the last parameter
    // static void daftarPengunjungDuaVarargs(String... namaPengunjung, int... nomorMeja) {
    // }

    public static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");
        System.out.println();
        daftarPengunjung(2, "Andi");
        System.out.println();
        daftarPengunjung(3); // 0 nama pengunjung setelah nomor meja tetap valid
    }
}
