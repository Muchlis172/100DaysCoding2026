package Day;

import java.util.Scanner;

public class Day92 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan angka desimal: ");
        double angka = sc.nextDouble();

        System.out.println("Method floor : "+Math.floor(angka));
        System.out.println("Method ceil  : "+Math.ceil(angka));
        System.out.println("Method round : "+Math.round(angka));
    }
}
