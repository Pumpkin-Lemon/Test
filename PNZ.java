import java.util.Scanner;

public class PNZ {
    
    public static void main (String [] args) {
        
       Scanner input = new Scanner(System.in);
       
       
       //ให้ผู้ใช้ใส่ค่าตัวเลข
       
        System.out.print("Enter a number: ");
      
        int n = input.nextInt();
       
       
       
       //ตรวจการเป็น + , - หรือ 0
       
        if (n > 0) {                       
           
           System.out.println("Positive");            
       
       
            }
            else if (n == 0) {  
                
                System.out.println("Zero");
                
                
        }
        else {
       
           System.out.println("Negative");
       
        }

        
        
        //ปิด scanner
        input.close();


    }

}