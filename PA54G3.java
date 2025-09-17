import java.util.Scanner;

public class PA54G3 {
    
    public static void main(String [] args) {
        
        
        double k = 8.9875 * Math.pow(10, 9);
        
    
        Scanner input = new Scanner(System.in);
        
        
        //ให้ผู้ใช้ใส่ค่าตัวแปร
        
        System.out.print("q1 = ");
        double q1 = input.nextDouble() * Math.pow(10, -6);
        
        System.out.print("q2 = ");
        double q2 = input.nextDouble() * Math.pow(10, -6);
        
        System.out.print("r = ");
        double r = input.nextDouble();
        
        
        //สมการ
        double F = k * ((q1 * q2) / Math.pow(r, 2));
        
        
        //แสดงผลลัพธ์
        System.out.println("Force: " +String.format("%.2f", F)+ " N");
        
        
        //ปิด scanner
        input.close();
        
  }
  
}