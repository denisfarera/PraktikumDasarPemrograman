package Pertemuan14;

import java.util.Scanner;

public class RekapLaundry07B {

    static Scanner sc = new Scanner(System.in);

    
    static void inputData(int[][] data, String[] namaLayanan, String[] namaHari) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nLayanan: " + namaLayanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Berat cucian " + namaHari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(String[] namaLayanan, int[] harga, int[][] data, String[] namaHari) {
        System.out.printf("%-15s%-12s", "Layanan", "Harga/kg");
        for (String hari : namaHari) {
            System.out.printf("%-10s", hari);
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s%-12s", namaLayanan[i], String.format("Rp%,d", harga[i]));
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static int totalPerHari(int[][] data, int idxHari) {
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            total += data[i][idxHari];
        }
        return total;
    }

    static void tampilLayananTertinggi(String[] namaLayanan, int[][] data) {
        int idxTertinggi = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxTertinggi)) {
                idxTertinggi = i;
            }
        }
        System.out.println("Layanan dengan total tertinggi: " + namaLayanan[idxTertinggi]
                + " (" + totalPerLayanan(data, idxTertinggi) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxTersibuk = 0;
        for (int j = 1; j < data[0].length; j++) {
            if (totalPerHari(data, j) > totalPerHari(data, idxTersibuk)) {
                idxTersibuk = j;
            }
        }
        return idxTersibuk;
    }

    static void tampilPendapatan(String[] namaLayanan, int[] harga, int[][] data) {
        int totalPendapatan = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.printf("%-15s: Rp%,d%n", namaLayanan[i], pendapatan);
            totalPendapatan += pendapatan;
        }
        System.out.printf("%-15s: Rp%,d%n", "TOTAL", totalPendapatan);
    }

    public static void main(String[] args) {
        System.out.println("=== REKAP LAUNDRY (JUMLAH LAYANAN & HARI DINAMIS) ===");
        System.out.print("Jumlah layanan: ");
        int jumlahLayanan = sc.nextInt();
        System.out.print("Jumlah hari   : ");
        int jumlahHari = sc.nextInt();
        sc.nextLine();  

        if (jumlahLayanan <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah layanan dan jumlah hari harus lebih dari 0.");
            return;
        }

        String[] namaLayanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        String[] namaHari = new String[jumlahHari];
        int[][] data = new int[jumlahLayanan][jumlahHari];

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + " : ");
            namaLayanan[i] = sc.nextLine();
            System.out.print("Harga per kg   : ");
            harga[i] = sc.nextInt();
            sc.nextLine();   
        }

        for (int j = 0; j < jumlahHari; j++) {
            namaHari[j] = "Hari ke-" + (j + 1);
        }

        inputData(data, namaLayanan, namaHari);

        System.out.println("\n=== TABEL BERAT CUCIAN (kg) ===");
        tampilTabel(namaLayanan, harga, data, namaHari);

        System.out.println("\n=== TOTAL BERAT PER LAYANAN ===");
        for (int i = 0; i < namaLayanan.length; i++) {
            System.out.println(namaLayanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        tampilLayananTertinggi(namaLayanan, data);

        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + namaHari[idxHari]
                + " (" + totalPerHari(data, idxHari) + " kg)");

        System.out.println("\n=== PENDAPATAN ===");
        tampilPendapatan(namaLayanan, harga, data);

        sc.close();
    }
}
