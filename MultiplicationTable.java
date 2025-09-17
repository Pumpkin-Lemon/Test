import java.util.Scanner;

public class MultiplicationTable {
    
    public static void main (String args[]) {
        
        
        System.out.println("Multiplication Table");
        
 
        Scanner input = new Scanner(System.in);
        
        
        // รับค่าจากผู้ใช้

        System.out.print("Enter the number: ");
        
        int n = input.nextInt();
        
        
        
        //เริ่ม loop for
        
        for (int i = 1 ; i <= 12 ; i++ ) {
            
            
            System.out.println(n + " * " + i + " = " + (n * i));
        
        }

      
        
        
        //ปิด Scanner
        input.close();
        
        
  }
  
}