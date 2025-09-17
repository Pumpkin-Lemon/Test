import java.util.Scanner;

public class G3_2_1 {

    public static void main (String [] args) {
        
       Scanner input = new Scanner(System.in);
       
       
       
       //บอกให้ผู้ใช้ใส่ค่าตัวแปร
       
       System.out.print("Enter two numbers: ");
       int a = input.nextInt();
       int b = input.nextInt();
       
       
       
       //Process
       if (a > b) {
           
           System.out.println("a > b");
                
           
                }
                else if (a == b) {
                    
                System.out.println("a = b");
                
                
                }
                else if (a < b) {
                    
                System.out.println("a < b");
                
                    
                }
       
       
       //ปิด scanner
       input.close();
       
    }
}