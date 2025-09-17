import java.util.Scanner;

public class PA55TriangleType {
    
    public static void main(String [] args) {
        
    
        Scanner input = new Scanner(System.in);
        
        
        //ให้ผู้ใช้ใส่ค่าตัวแปร
        
        System.out.print("Enter the three sides of the triangle: ");
        String side = input.nextLine();
        
        
        
        //แยกค่าความยาวด้านตามช่องว่าง
        String[] sides = side.split(" ");
        
        
        
        // แปลงค่าจาก String เป็น double
        double s1 = Double.parseDouble(sides[0]);
        double s2 = Double.parseDouble(sides[1]);
        double s3 = Double.parseDouble(sides[2]);
        
        
        
        //แสดงผลลัพธ์ตามเงื่อนไขว่าเป็นสามเหลี่ยมประเภทไหน
        if (s1 == s2 && s2 == s3) {
        System.out.println("The triangle is Equilateral.(สามเหลี่ยมด้านเท่า)");
            
            
            } 
            else if (s1 == s2 || s2 == s3 || s1 == s3) {
            System.out.println("The triangle is Isosceles.(สามเหลี่ยมหน้าจั่ว)");
            
            
        }
        else {
        System.out.println("The triangle is Scalene.(สามเหลี่ยมด้านไม่เท่า)");    
        
        
    }
        
        
        //ปิด scanner
        input.close();
        
        
        
    }
  
}