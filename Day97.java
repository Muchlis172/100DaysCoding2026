import java.util.Scanner;

class Day97{
  public static void main(String[]args){
    Scanner sc = new Scanner(System.in);

    int a = sc.nextInt();
    System.out.println("Hasil faktorial "+a+" adalah "+faktorial(a));
  }
  static int faktorial(int n) {
    if (n <= 1) return 1;
    
    return n * faktorial(n - 1); 
  }
}
