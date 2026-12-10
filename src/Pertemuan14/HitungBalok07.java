package Pertemuan14;

import java.util.Scanner;

public class HitungBalok07 {
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int Volume = hitungLuas(a, b) * tinggi;
        return Volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int luasPermukaan = 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
        return luasPermukaan;
    }

    public static void main(String[] args) {
        Scanner Denis = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {
            System.out.println("Balok ke-" + i);
            System.out.print("Masukkan Panjang: ");
            int p = Denis.nextInt();
            System.out.print("Masukkan Lebar: ");
            int l = Denis.nextInt();
            System.out.print("Masukkan Tinggi: ");
            int t = Denis.nextInt();

            System.out.println("Luas permukaan balok adalah: " + hitungLuasPermukaanBalok(p, l, t));
            System.out.println("Volume balok adalah: " + hitungVolume(t, p, l));
        }
        Denis.close();
    }
}