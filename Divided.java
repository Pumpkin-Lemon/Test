import java.util.Scanner;

public class Divided {
    
    public static void main (String args[]) {
        
 
        Scanner input = new Scanner(System.in);
        
        
        
        
        // รับค่าจากผู้ใช้

        System.out.print("Enter the integer: ");
        
        int n = input.nextInt();
        
        
        
                
                //เริ่ม loop for
        
                for (int i = 1; i <= Math.abs(n) ; i++) {
                    
                    
                    //กรณีจำนวนเต็มบวก
                    
                    if (n > 0 && n % i == 0) {
                
                        System.out.print( i + " ");
            
                    }   
                    
                    
                    //กรณีจำนวนเต็มลบ
                    
                    else if (n < 0 && n % i == 0) {
                        
                        System.out.print( (-i) + " ");
                    }
                
                }
                
               
               
        
        //ปิด Scanner
        input.close();
        
        
  }
  
}