import java.util.Scanner;

class Day96{
  public static void main(String[]args){
    Scanner sc = new Scanner(System.in);

    int sisi = sc.nextInt();
    System.out.println("Luas persegi dengan panjang sisi "+sisi+" : "+hitungLuasPersegi(sisi));
    
  }
  static int hitungLuasPersegi(int sisi){
    return sisi*sisi;
  }
}
