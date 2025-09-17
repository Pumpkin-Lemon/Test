import java.util.Scanner;

public class Sum35 {

    public static void main (String [] args) {
        
       Scanner input = new Scanner(System.in);
       
       
       
       //บอกให้ผู้ใช้ใส่ค่าตัวแปร
       
       System.out.print("ป้อนค่า n: ");
       
       int n = input.nextInt();
       
       
       //ตัวเก็บผลรวม
       
       int sum = 0;
       
       
       
        //เริ่ม loop for
        
        for (int i = 1; i <= n; i++) {
            
            
             // ตรวจสอบว่าตัวเลข i หารด้วย 3 หรือ 5 ลงตัว
             
            if (i % 3 == 0 || i % 5 == 0) {
                
                
                
                // เพิ่มค่า i เข้าไปในผลรวม
                
                sum += i;  
            
                
            }
            
                
        }
            
            
            
            // แสดงผลลัพธ์
            
             System.out.println("ผลรวมของตัวเลขที่หารด้วย 3 หรือ 5 ลงตัว: " + sum);
            
            
            
            //ปิด Scanner
            
            input.close();
        
            
        }


  }