class Day91{
  public static void main(String[]args){
    cekLulus("Zora", 61);
    double persegi1 = hitungLuasPersegi(61);
    System.out.println("luas persegi: "+persegi1;
  }
  static void cekLulus(String nama, int nilai){
    if(nilai<60){
      System.out.println(nama+" Enginering");
      return;
    }else{
      System.out.println("gg kamu termasuk dari 30 dari 120 orang yg lolos PBO");
    }
    System.out.println(nama+" ini sertifikatmu");
  }
  static double hitungLuasPersegi(double s){
    return s*s;
  } 
}
