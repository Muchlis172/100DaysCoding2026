import java.util.Scanner;

public class Day99 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

         int n = input.nextInt();
      
         for (int i = 1; i <= n; i++) {
            int jumlahFaktor = 0;

            // Cek berapa banyak angka yang bisa membagi habis 'i'
            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    jumlahFaktor++;
                }
            }
            if (jumlahFaktor == 2) {
                System.out.print(i + " ");
            }
        }
    }
}
