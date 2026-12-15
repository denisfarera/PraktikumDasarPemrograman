package Pertemuan14;

import java.util.Scanner;

public class TabungKerucut07 {

    static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }
    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }
    static double luasPermukaanTabung(double r, double t) {
        return 2 * Math.PI * r * (r + t);
    }
    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;
        double r, t;

        do {
            System.out.println("\n=== MENU BANGUN RUANG ===");
            System.out.println("1. Luas Lingkaran");
            System.out.println("2. Volume Tabung");
            System.out.println("3. Luas Permukaan Tabung");
            System.out.println("4. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();

            if (pilihan >= 1 && pilihan <= 4) {
                System.out.print("Jari-jari (r): ");
                r = sc.nextDouble();

                t = 0;
                if (pilihan != 1) {
                    System.out.print("Tinggi (t): ");
                    t = sc.nextDouble();
                }
                if (pilihan == 1) {
                    System.out.printf("Luas lingkaran = %.2f%n", luasLingkaran(r));
                } else if (pilihan == 2) {
                    System.out.printf("Volume tabung = %.2f%n", volumeTabung(r, t));
                } else if (pilihan == 3) {
                    System.out.printf("Luas permukaan tabung = %.2f%n", luasPermukaanTabung(r, t));
                } else {
                    System.out.printf("Volume kerucut = %.2f%n", volumeKerucut(r, t));
                }
            } else if (pilihan == 0) {
                System.out.println("Program selesai.");
            } else {
                System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);
        sc.close();
    }
}