import java.util.Scanner;

public class G2 {
    
    public static void main(String[] args) {
        
        
        //ตัวแปรที่บังคับ
        int n = 1;
        
        
        // สร้าง Scanner ในการรับค่าตัวแปร
        Scanner scanner = new Scanner(System.in);
        
        
        
        // ผู้ใช้ใส่ค่าตัวแปร
        System.out.print("โปรดใส่ค่า P: ");
        int P = scanner.nextInt();
        
        
        System.out.print("โปรดใส่ค่า r: ");
        double r = scanner.nextDouble() / 100;      //แปลงเป็นทศนิยม 2 ตำแหน่ง
        
        
        System.out.print("โปรดใส่ค่า t: ");
        int t = scanner.nextInt();
        
        
        
        //สมการ
        double A = P * Math.pow(1 + (r / n), n * t );
        
        
        
        //แสดงผลลัพธ์
        System.out.println("ค่า A เมื่อกำหนด t = " +t+   " คือ: " +A);
        
        
        
        //ปิด scanner
        scanner.close();
        
        
        
    }
    
    
}