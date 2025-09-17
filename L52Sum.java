import java.util.Scanner;

public class L52Sum {
    
    public static void main (String args[]) {
        
        
        System.out.println("Sum");
        
 
        Scanner input = new Scanner(System.in);
        
        
        // รับค่าจากผู้ใช้

        System.out.print("Enter the number: ");
        
        int n = input.nextInt();
        
        
        
            if (n > 1) {
                
                
                //เริ่ม loop for
        
                int sum = 0;
                
                for (int i = 1; i <= n; i++) {
                
                
                // sum = sum + i;  
                
                sum += i;
                
                
                }
                
                System.out.println("Sum: " + sum); 

                
            }
            else {
                
               System.out.println("The number must be greater than 1!"); 
               
            }
        
        
        
        
        //ปิด Scanner
        input.close();
        
        
  }
  
}