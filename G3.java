import java.util.Scanner;

public class G3 {
    
    public static void main(String[] args) {
        
        
        // สร้าง Scanner ในการรับค่าตัวแปร
        Scanner scanner = new Scanner(System.in);
        
        
        
        // ผู้ใช้ใส่ค่าตัวแปร
        System.out.print("Enter P: ");
        int P = scanner.nextInt();
        
        
        System.out.print("Enter i: ");
        double i = scanner.nextDouble() / (100 * 12);   //แปลงเป็นทศนิยม 2 ตำแหน่ง แล้วหาร 12 ต่อ
        
        
        System.out.print("Enter n: ");
        int n = scanner.nextInt() * 12;                 //คูณ 12
        
        
        
        //สมการ
        double M = P *  ( (i * Math.pow(1 + i, n)) / ((Math.pow(1 + i, n)) - 1) );
        
        
        
        //ปัดเศษเป็นจำนวนเต็มตามหลักคณิตศาสตร์
        int roundedM = (int) Math.round(M);
        
        
        
        //แสดงผลลัพธ์
        System.out.println("M is " +roundedM+ " When P = " +P);
        
        
        
        
        //ปิด scanner
        scanner.close();
        
        
        
    }
    
    
}