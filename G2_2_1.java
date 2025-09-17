import java.util.Scanner;

public class G2_2_1 {

    public static void main (String [] args) {
        
       Scanner input = new Scanner(System.in);
       
       
       
       //บอกให้ผู้ใช้ใส่ค่าตัวแปร
       
       System.out.print("Enter three numbers: ");
       int num1 = input.nextInt();
       int num2 = input.nextInt();
       int num3 = input.nextInt();
       
       
       
       //Process
       if (num1 > num2 && num1 > num3) {
           
           System.out.println(num1);
                
           
                }
                else if (num2 > num1 && num2 > num3) {
                    
                System.out.println(num2);
                
                
        }
        else {
                    
            System.out.println(num3);
                
                    
    }
       
       
       //ปิด scanner
       input.close();
       
    }
}