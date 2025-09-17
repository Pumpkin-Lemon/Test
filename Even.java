import java.util.Scanner;

public class Even {

    public static void main (String [] args) {
        
       Scanner input = new Scanner(System.in);
       
       
       
       //บอกให้ผู้ใช้ใส่ค่าตัวแปร
       
       System.out.print("ป้อนตัวเลข: ");
       
       int n = input.nextInt();
       
       int i = 1;
       
       System.out.println("เลขคู่ระหว่าง 1 - " + n + ": ");
       
       
       //ใช้ loop do-while
       
        do { 
        
        
            if (i % 2 == 0) {
                
               
                System.out.print(i + " ");
                
                
            }
            
            
        
        
        
        // ค่าอัพเดท
        
        i++; 
        
       
        
        
        
        // เงื่อนไข
        } while (i <= n);

       
       
       
       
       //ปิด scanner
       input.close();
       
    }
}