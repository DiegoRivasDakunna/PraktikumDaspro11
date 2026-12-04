package Pertemuan14;

import java.util.Scanner;

public class kafe11 {

    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam – Rp 15,000");
        System.out.println("2. Cappuccino – Rp 20,000");
        System.out.println("3. Latte – Rp 22,000");
        System.out.println("4. Teh Tarik – Rp 12,000");
        System.out.println("5. Roti Bakar – Rp 10,000");
        System.out.println("6. Mie Goreng – Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static int hitungTotalHarga11(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persenDiskon = 0;

        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            persenDiskon += 50;
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            persenDiskon += 30;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            persenDiskon += 10;
        }

        // Kalikan dulu dengan persenDiskon sebelum dibagi 100 agar pembagian int tidak terpotong jadi 0
        int nominalDiskon = (total * persenDiskon) / 100;
        return nominalDiskon;
    }

    public static void main(String[] args) {
        Scanner Diego = new Scanner(System.in);

        String namaPelanggan = "Andi";
        boolean isMember = true;

        Menu(namaPelanggan, isMember);

        System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
        int pilihanMenu = Diego.nextInt();

        System.out.print("Masukkan jumlah item yang ingin dipesan: ");
        int banyakItem = Diego.nextInt();

        Diego.nextLine(); // Membersihkan newline sisa nextInt()
        System.out.print("Masukkan kode promo: ");
        String kodePromo = Diego.nextLine();

        int totalHarga = hitungTotalHarga11(pilihanMenu, banyakItem);
        int besarDiskon = hitungDiskon(totalHarga, kodePromo, isMember);
        int totalBayar = totalHarga - besarDiskon;

        System.out.println("\n===== RINGKASAN PEMBAYARAN =====");
        System.out.println("Total harga   : Rp" + totalHarga);
        System.out.println("Besar diskon  : Rp" + besarDiskon);
        System.out.println("Total bayar   : Rp" + totalBayar);

        Diego.close();
    }
}