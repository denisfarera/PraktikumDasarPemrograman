package Pertemuan13;

import java.util.Scanner;

public class TugasMandiri07 {
    public static void main(String[] args) {
        Scanner Denis = new Scanner(System.in);

        int[][] survei = new int[10][6];
        int total = 0;

        System.out.println("=== INPUT HASIL SURVEI (jawaban 1 - 5) ===");
        for (int i = 0; i < survei.length; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < survei[i].length; j++) {
                System.out.print("  Pertanyaan ke-" + (j + 1) + ": ");
                survei[i][j] = Denis.nextInt();
            }
        }

        System.out.println("\n=== RATA-RATA TIAP RESPONDEN ===");
        for (int i = 0; i < survei.length; i++) {
            int jml = 0;
            for (int j = 0; j < survei[i].length; j++) {
                jml += survei[i][j];
                total += survei[i][j];
            }
            double rataResponden = (double) jml / survei[i].length;
            System.out.printf("Responden ke-%d : %.2f%n", i + 1, rataResponden);
        }

        System.out.println("\n=== RATA-RATA TIAP PERTANYAAN ===");
        for (int j = 0; j < survei[0].length; j++) {
            int jml = 0;
            for (int i = 0; i < survei.length; i++) {
                jml += survei[i][j];
            }
            double rataPertanyaan = (double) jml / survei.length;
            System.out.printf("Pertanyaan ke-%d : %.2f%n", j + 1, rataPertanyaan);
        }

        double rataKeseluruhan = (double) total / (survei.length * survei[0].length);
        System.out.println("\n=== RATA-RATA KESELURUHAN ===");
        System.out.printf("Rata-rata keseluruhan : %.2f%n", rataKeseluruhan);
        Denis.close();
    }
}
