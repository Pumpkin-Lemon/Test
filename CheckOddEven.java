import java.util.Scanner;

public class CheckOddEven {     // saved as "CheckOddEven.java"

   public static void main(String[] args) {
      
      Scanner input = new Scanner (System.in);
      
      
      
      // set the value of number here!
      
      System.out.print("Enter an integar: ");
      int number = input.nextInt();       
      
      
      
      System.out.println("The number is " + number);
      
      
        if (number % 2 == 0) {
         System.out.println("Is even");
         
         
        } 
        else {
         System.out.println("Is odd");
    
    
    
        // close Scanner
        input.close();    
        
        
        }
   }
}
