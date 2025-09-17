import java.util.Scanner;

public class LeapYear {
    
    public static void main (String args[]) {
        
        
        System.out.println("Leap Year");
        
        
        //Input
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Please enter the Year: ");
        int year = input.nextInt();     
        
        
        
        
        //ตรวจสอบการเป็นปีอธิกสุรทิน
        
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
        
       
       
        
        //Output    
            
            System.out.println(year + " is a leap year");
            
        }
        else {
            
            System.out.println(year + " is not a leap year");
        
        }
        
        
        
        // Close the scanner
        input.close();
      
        
        
  }
  
}