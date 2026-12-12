package Pertemuan15;

import java.util.Scanner;

public class NilaiMhs07 {

    public static double hitungNilaiAkhir(int kuis, int uts, int uas, double rataTugas) {
        return (35 * kuis + 15 * uts + 30 * uas + 20 * rataTugas) / 100;
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nama, status, tambah;
        int kuis, uts, uas, tugas, totalTugas;
        double rataTugas, na;
        int jumlahMhs = 0, jumlahLulus = 0, jumlahTidakLulus = 0;

        System.out.println("=== REKAP NILAI MAHASISWA ===");

        do {
            System.out.println("\nMahasiswa ke-" + (jumlahMhs + 1));
            System.out.print("Nama       : ");
            nama = sc.nextLine();
            System.out.print("Nilai Kuis : ");
            kuis = sc.nextInt();
            System.out.print("Nilai UTS  : ");
            uts = sc.nextInt();
            System.out.print("Nilai UAS  : ");
            uas = sc.nextInt();

            totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                do {
                    System.out.print("Nilai Tugas " + i + " : ");
                    tugas = sc.nextInt();
                    if (tugas < 0 || tugas > 100) {
                        System.out.println("Nilai tidak valid, ulangi!");
                    }
                } while (tugas < 0 || tugas > 100);
                totalTugas += tugas;
            }

            rataTugas = totalTugas / 5.0;

            na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            status = tentukanStatus(na);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.println("\nHasil untuk " + nama);
            System.out.printf("Rata-rata Tugas : %.2f%n", rataTugas);
            System.out.printf("Nilai Akhir     : %.2f%n", na);
            System.out.println("Status          : " + status);

            System.out.print("\nTambah mahasiswa? (y/t): ");
            tambah = sc.next();
            sc.nextLine();

        } while (tambah.equalsIgnoreCase("y"));

        System.out.println("\n=== REKAP AKHIR ===");
        System.out.println("Jumlah mahasiswa   : " + jumlahMhs);
        System.out.println("Jumlah lulus       : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus : " + jumlahTidakLulus);

        sc.close();
    }
}
