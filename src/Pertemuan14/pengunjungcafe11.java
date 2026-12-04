package Pertemuan14;

public class pengunjungcafe11 {
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra");
        System.out.println();
        daftarPengunjung("Andi");
        System.out.println();
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");
        System.out.println();

        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu);
    }
}

