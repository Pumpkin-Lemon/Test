import java.util.Scanner;

public class nTom {
    
  public static void main(String args[]) {
      
      Scanner input = new Scanner(System.in);
      
      
      
      //ใส่ค่าตัวแปร
      
      System.out.print("n: ");
      int n = input.nextInt();
      
      
      System.out.print("m: ");
      int m = input.nextInt();
      
      
      
      System.out.print("From 1 to " +n+ ", the numbers that are divisible by " +m+ " are: ");
      
      
      
      //วนถึงจำนวน n
      
      for (int i = 1; i <= n; i++) {
          
          
          
          //ตรวจสอบว่าหาร m ลงตัว
          
          if (i % m == 0) {
              
              System.out.print(i + " ");
    
              
          }
    
      }
    
      
    //ปิด scanner
    
    input.close();
  
      
  }
  
}