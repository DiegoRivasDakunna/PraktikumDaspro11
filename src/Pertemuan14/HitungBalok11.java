package Pertemuan14;

import java.util.Scanner;

public class HitungBalok11 {
    public static void main(String[] args) {
        Scanner Diego = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.println("Masukkan panjang");
        p = Diego.nextInt();

        System.out.println("Masukkan lebar");
        l = Diego.nextInt();

        System.out.println("Masukkan tinggi");
        t = Diego.nextInt();

        L = p * l;
        System.out.println("Luas persegi panjang adalah " + L);

        vol = p * l * t;
        System.out.println("Volume balok adalah " + vol);

        Diego.close();
    }
}