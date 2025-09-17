import java.util.Scanner;

public class Calculator {
    
    public static void main (String [] args) {
        
       Scanner input = new Scanner(System.in);
       
       
       //ให้ผู้ใช้ใส่ค่าตัวแปร และเครื่องหมาย
       
        System.out.print("Enter the value of a: ");
        double a = input.nextDouble();
        
        
        System.out.print("Enter the value of b: ");
        double b = input.nextDouble();
       
        System.out.print("Enter an operator (+, -, *, /): ");
        char operator = input.next().charAt(0);                 // "+" --> '+' เปลี่ยน String เป็น Char
        
       
       double result = switch (operator) {
            
            
            case '+' -> a + b;
       
            case '-' -> a - b;
            
            case '*' -> a * b;
            
            
            //special case
            
            case '/' -> {
                
                if (b != 0) {
                    
                    yield a / b;                                // หารไปตามปกติ
                    
                    
                }
                else {                                          // ตัวส่วนห้ามเป็น 0 !
                    
                   throw new IllegalArgumentException("Error: Division by Zero");
                   
                }
                
            }
            
            
            default -> throw new IllegalArgumentException("Error: Invalid Operator");
        
        };
        
        
        
        //Output
        System.out.println(result);
    
        
        
        //ปิด scanner
        input.close();
    
    
  }
  
  
}