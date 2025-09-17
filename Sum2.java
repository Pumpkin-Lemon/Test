import java.util.Scanner;

public class Sum2 {
    
    public static void main (String args[]) {
        
        
        System.out.println("Sum2");
        
 
        Scanner input = new Scanner(System.in);
        
        
        // รับค่าจากผู้ใช้

        System.out.print("Enter the value of n: ");
        
        int n = input.nextInt();
        
        
        System.out.print("Enter the value of m: ");
        
        int m = input.nextInt();
        
        
        
            if (m > n) {
                
                
                //เริ่ม loop for
        
                int sum = 0;
                
                for (int i = n; i <= m; i++) {
                
                
                // sum = sum + i;  
                
                sum += i;
                
                
                }
                
                System.out.println("Sum: " + sum); 

                
            }
            else {
                
               System.out.println("The value of 'm' must be greater than 'n' !"); 
               
            }
        
        
        
        
        //ปิด Scanner
        input.close();
        
        
  }
  
}