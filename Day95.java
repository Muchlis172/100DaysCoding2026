import java.util.Scanner;

class Day95{
  public static void main(String[]args){
    Scanner sc = new Scanner(System.in);

    double angka1 = sc.nextDouble();
    double angka2 = sc.nextDouble();
    
    double totalPenjumlahan = penjumlahan(angka1, angka2);
    double totalPengurangan = pengurangan(angka1, angka2);
    double totalPerkalian = perkalian(angka1, angka2);
    double totalPembagian = pembagian(angka1, angka2);

    System.out.println("Hasil "+angka1+" + "+angka2+" = "+totalPenjumlahan);
    System.out.println("Hasil "+angka1+" - "+angka2+" = "+totalPengurangan);
    System.out.println("Hasil "+angka1+" x "+angka2+" = "+totalPerkalian);
    System.out.println("Hasil "+angka1+" / "+angka2+" = "+totalPembagian);
 
  }
  static double penjumlahan(double a, double b){
    return a+b;
  }
  static double pengurangan(double a, double b){
    return a-b;
  }
  static double perkalian(double a, double b){
    return a*b;
  }
  static double pembagian(double a, double b){
    return a/b;
  }
}
