import java.util.Scanner;

public class EvenOdd { 

   public static void main(String[] args) {
      
      Scanner input = new Scanner (System.in);
      
      
      
      // ตัวแปร
      
      System.out.print("Please input integer: ");
      int number = input.nextInt();       
      
      
     //Process
      
      System.out.print("The number " + number);
      
      
        if (number % 2 == 0) {
         System.out.println(" is even");
         
         
        } 
        else {
         System.out.println(" is odd");
    
    
    
        // ปิด Scanner
        input.close();    
        
        
        }
        
   }
   
   
}