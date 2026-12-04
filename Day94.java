import java.util.Scanner;

class Day94{
  public static void main(String[]args){
    Scanner sc = new Scanner(System.in);

    System.out.print("Say haii ke: ");
    String nama = sc.nextLine();
    
    sapa(nama);
  }
  static void sapa(String nama){
    System.out.println("Haii "+nama);
  }
}
