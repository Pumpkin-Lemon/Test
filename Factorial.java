import java.util.Scanner;

public class Factorial {
    
    public static void main(String args[]) {
        
        
        Scanner input = new Scanner(System.in);
        
        
        
        // รับค่าจากผู้ใช้
        System.out.print("Enter the number: ");
        int n = input.nextInt();
        
        
        
        //เริ่ม loop for
        
        int fac = 1;
        
        for (int i = 1; i <= n; i++) {
            
            // fac = fac * i;  
            fac *= i;
        
        }
        
        
        System.out.println("Factorial: " + fac); 
        
        
        //ปิด Scanner
        input.close();
    
    
    }
    
}
