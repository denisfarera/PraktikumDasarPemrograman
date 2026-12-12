package Pertemuan15;

import java.util.Scanner;

public class Pegawai07 {
    public static int cariJamTerbanyak(int[] jamKerjaPegawai) {
        int terbanyak = jamKerjaPegawai[0];   
        for (int i = 1; i < jamKerjaPegawai.length; i++) {
            if (jamKerjaPegawai[i] > terbanyak) {
                terbanyak = jamKerjaPegawai[i];   
            }
        }
        return terbanyak;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== REKAP JAM KERJA PEGAWAI ===");
        System.out.print("Jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        int[][] jamKerja = new int[jumlahPegawai][5];
        String[] nama = new String[jumlahPegawai];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("\nPegawai ke-" + (i + 1));
            System.out.print("Nama : ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                do {
                    System.out.print("Jam kerja hari " + (j + 1) + " : ");
                    jamKerja[i][j] = sc.nextInt();
                    if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12);
            }
            sc.nextLine();
        }

        int[] totalPerHari = new int[5];

        System.out.println("\n=== HASIL PER PEGAWAI ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalPegawai = 0;
            for (int j = 0; j < 5; j++) {
                totalPegawai += jamKerja[i][j];
                totalPerHari[j] += jamKerja[i][j];
            }

            int terbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalPegawai);

            System.out.println("\nNama              : " + nama[i]);
            System.out.println("Total jam kerja   : " + totalPegawai);
            System.out.println("Jam terbanyak/hari: " + terbanyak);
            System.out.println("Status            : " + status);
        }

        int hariTertinggi = 0;
        System.out.println("\n=== TOTAL JAM KERJA SELURUH PEGAWAI ===");
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + " : " + totalPerHari[j] + " jam");
            if (totalPerHari[j] > totalPerHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("Hari dengan total tertinggi: hari " + (hariTertinggi + 1)
                + " (" + totalPerHari[hariTertinggi] + " jam)");

        sc.close();
    }
}