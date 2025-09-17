import java.util.Scanner;

public class IntDouble {
    
    public static void main(String[] args) {
        
        
        // สร้าง Scanner ในการรับค่าตัวแปร
        Scanner input = new Scanner(System.in);
        
        
        
        // ใส่ค่าตัวแปร
        System.out.print("ึPlease input integer a: ");
        
        int a = input.nextInt();
        
        
        
        System.out.print("Please input decimal b: ");
        
        Double b = input.nextDouble();
        
        
        
        // Process + Output
        
        if ( a > b ) {
            
            System.out.printf("%d %.1f", a, b);
            
            
            
            
        } else {
            
            System.out.printf("%.1f %d", b, a);
         
        }
        
        
        
        
        //ปิด scanner
        input.close();
        
        
        
    }
    
    
    
}