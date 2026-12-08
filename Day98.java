import java.util.Scanner;

class Day98 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan suku ke-: ");
        int a = sc.nextInt();
        
        System.out.println("Hasil Fibonacci: " + fibonacci(a));
    }

    static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}
