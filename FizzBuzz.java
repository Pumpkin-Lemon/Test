import java.util.Scanner;

public class FizzBuzz {

    public static void main (String [] args) {
        
        
       Scanner input = new Scanner(System.in);
       
       
       
       //บอกให้ผู้ใช้ใส่ค่าตัวแปร
       
       System.out.print("Enter a number: ");
       
       int n = input.nextInt();
       
       
       
       //ใช้ loop for
       
        for (int i = 1; i <= n; i++) {
            
            
            if ((i % 3 == 0) && (i % 5 == 0) ) {
                
                System.out.println("FizzBuzz");
                
                
                }
                else if ((i % 3 == 0) && (i % 5 != 0)) {
                
                    System.out.println("Fizz");
                
                
                }
                else if ((i % 3 != 0) && (i % 5 == 0)) {
                
                System.out.println("Buzz");
                
                
            }
            else {
                
                System.out.println(i);
            }
            
            
        }

       
       
       
       
       //ปิด scanner
       input.close();
       
    }
}