import java.util.Scanner;

class Day90{
  public static void main(String[]args){
    Scanner sc = new Scanner(System.in);

    System.out.println("<<<Simulasi ambil gaji>>>");
    sapa("Bosss");
    System.out.println("Halo, mau ambil gaji?(Iya/Tidak)");
    String jawab1 = sc.nextLine();
    if(jawab1.equalsIgnoreCase("Iya")){
      System.out.println("Kemarin Lembur kamu berapa jam?");
      int lembur = sc.nextInt();
      int gaji = hitungGaji(4500000,lembur);
      System.out.println("ohh nih gaji kamu : "+gaji);
    }else{
      System.out.println("Yateruss ngapain ludisini?!!");
    }
  }
  static void sapa(String nama){
    System.out.println("Halo pak "+nama);
  }
  static int hitungGaji(int gaji, int lembur){
    int lemburPerJam = 20000;
    lembur = lembur*lemburPerJam;
    return gaji+lembur;
  }
}
