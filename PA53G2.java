import java.util.Scanner;

public class PA53G2 {
    
    public static void main(String [] args) {
        
        
        double G = 6.674e-11;
        
    
        Scanner input = new Scanner(System.in);
        
        
        //ให้ผู้ใช้ใส่ค่าตัวแปร
        
        System.out.print("Enter the mass of m1 in kilograms: ");
        double m1 = input.nextDouble();
        
        System.out.print("Enter the mass of m2 in kilograms: ");
        double m2 = input.nextDouble();
        
        System.out.print("Enter the distance d in meters: ");
        double d = input.nextDouble();
        
        
        //สมการ
        double F = (G * m1 * m2) / Math.pow(d, 2);
        
        
        //แปลงค่าเป็น string พร้อมบังคับให้ 'e' เป็นตัวพิมพ์เล็ก
        //String.format("%e", F);
        
        
        //แสดงผลลัพธ์
        System.out.println("The gravitational force between the two objects is: " +String.format("%e", F)+ " N");
        
        
        
        //ปิด scanner
        input.close();
        
  }
  
}