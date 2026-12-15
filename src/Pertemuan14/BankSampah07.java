package Pertemuan14;

import java.util.Scanner;

public class BankSampah07 {

    static Scanner sc = new Scanner(System.in);

    static final double HARGA_PER_KG = 3000;
    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];   
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah ke-%d : %.2f kg%n", i + 1, setoran[i]);
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int indeksTerbanyak = 0;   
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeksTerbanyak]) {
                indeksTerbanyak = i;
            }
        }
        return indeksTerbanyak;
    }

    public static void main(String[] args) {
        System.out.println("=== BANK SAMPAH ===");
        System.out.print("Jumlah nasabah (N): ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0.");
            return;
        }

        double[] setoran = inputSetoran(n);

        System.out.println("\n=== DATA SETORAN ===");
        tampilSetoran(setoran);
        System.out.printf("Total setoran seluruh nasabah: %.2f kg%n", totalSetoran(setoran));

        System.out.println("\n=== SALDO NASABAH (Rp3.000 per kg) ===");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], HARGA_PER_KG);
            System.out.printf("Nasabah ke-%d : Rp%,.0f%n", i + 1, saldo);
        }

        int idx = nasabahTerbanyak(setoran);
        System.out.printf("%nSetoran terbanyak: nasabah ke-%d (%.2f kg)%n", idx + 1, setoran[idx]);
        sc.close();
    }
}
