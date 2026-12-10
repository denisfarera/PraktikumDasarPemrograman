package Pertemuan14;

import java.lang.Thread.State;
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

    public static void main(String[] args) {
        Scanner Denis = new Scanner(System.in);

        int p, l, t, L, vol;

        System.out.println("Masukkan Panjang");
        p = Denis.nextInt();

        System.out.println("Masukkan Lebar");
        l = Denis.nextInt();

        System.out.println("Masukkan Tinggi");
        t = Denis.nextInt();
        
        L = hitungLuas(p, l);
        System.out.println("Luas persegi panjang adalah: " + L);
        
        vol = hitungVolume(t, p, l);
        System.out.println("Volume balok adalah: " + vol);

        Denis.close();
    }
}
