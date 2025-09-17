import java.util.Scanner;

public class ComplexEquation {
    public static void main(String[] args) {
        
        
        // สร้าง Scanner ในการรับค่าตัวแปร
        Scanner scanner = new Scanner(System.in);
        
        
        
        // ใส่ค่าตัวแปร
        System.out.print("Enter value for a: ");
        double a = scanner.nextDouble();
        
        System.out.print("Enter value for b: ");
        double b = scanner.nextDouble();
        
        System.out.print("Enter value for c (must be non-negative): ");
        double c = scanner.nextDouble();
        
        System.out.print("Enter value for d: ");
        double d = scanner.nextDouble();
        
        System.out.print("Enter value for e: ");
        double e = scanner.nextDouble();
        
        System.out.print("Enter value for f (must be positive): ");
        double f = scanner.nextDouble();
        
        
        
        // ปิด Scanner
        scanner.close();
        
        
        
        // ตรวจสอบความถูกต้องของตัวแปร
        if (c < 0) {
            System.out.println("Error: c must be non-negative.");
            return;
        }
        if (f <= 0) {
            System.out.println("Error: f must be positive.");
            return;
        }
        
        
        
        // คำนวณสมการ
        double numerator = Math.pow(a, 2) + Math.pow(b, 2); //คำนวณกำลังสอง
        double sqrtC = Math.sqrt(c);                        //คำนวณ square root
        double denominator = d + e;                         //คำนวณตัวส่วน
        double logF = Math.log(f);                          //คำนวณ log
        
        if (denominator == 0) {                             //ตรวจสอบกรณีตัวส่วนได้ 0
            System.out.println("Error: Division by zero (d + e = 0).");
            return;
        }
        
        double z = (numerator * sqrtC / denominator) + logF;
        

        
        // แสดงผลลัพธ์
        System.out.printf("The result of the equation is: %.2f%n", z);

    }
    
}