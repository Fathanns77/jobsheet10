import java.util.Scanner;

public class Survei {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] survei = new int[10][6]; 

        // a. Menyimpan hasil survei
        System.out.println("=== INPUT HASIL SURVEI KEPUASAN PELANGGAN (Nilai 1-5) ===");
        for (int i = 0; i < survei.length; i++) {
            System.out.println("\nResponden ke-" + (i + 1));
            for (int j = 0; j < survei[i].length; j++) {
                while (true) {
                    System.out.print("Nilai pertanyaan ke-" + (j + 1) + " (1-5): ");
                    int nilai = sc.nextInt();
                    if (nilai >= 1 && nilai <= 5) {
                        survei[i][j] = nilai;
                        break;
                    } else {
                        System.out.println("Input tidak valid! Masukkan nilai antara 1 sampai 5.");
                    }
                }
            }
        }

        // b. Menampilkan nilai rata-rata untuk setiap responden
        System.out.println("\n=== RATA-RATA SETIAP RESPONDEN ===");
        for (int i = 0; i < survei.length; i++) {
            double totalResponden = 0;
            for (int j = 0; j < survei[i].length; j++) {
                totalResponden += survei[i][j];
            }
            System.out.printf("Rata-rata Responden ke-%d: %.2f\n", (i + 1), (totalResponden / survei[i].length));
        }

        // c. Menampilkan nilai rata-rata untuk setiap pertanyaan
        System.out.println("\n=== RATA-RATA SETIAP PERTANYAAN ===");
        for (int j = 0; j < survei[0].length; j++) {
            double totalPertanyaan = 0;
            for (int i = 0; i < survei.length; i++) {
                totalPertanyaan += survei[i][j];
            }
            System.out.printf("Rata-rata Pertanyaan ke-%d: %.2f\n", (j + 1), (totalPertanyaan / survei.length));
        }
    }
}