import java.util.Scanner;

public class BasicCalculation {
    
    public static void main (String args[]) {
        
        
        
        //Input
        
        Scanner input = new Scanner(System.in);
   
   
   
        System.out.println("Basic Calculation");
    
     
        
        System.out.print("Enter the value of n: ");
        double n = input.nextDouble();
        
        
        System.out.print("Enter the value of m: ");
        double m = input.nextDouble();
        
        
        System.out.print("Enter an operator (+, -, *, /, ^): ");
        char o = input.next().charAt(0);                           // "+" --> '+' เปลี่ยน String เป็น Char
            
        double result = switch (o) {
            
            
            case '+' -> n + m;
       
            case '-' -> n - m;
            
            case '*' -> n * m;
            
            case '/' -> n / m;
            
            case '^' -> Math.pow(n, m) ;
            
            default -> throw new IllegalArgumentException("Invalid Operator");
        
        };
        
        
        
        //Output
        System.out.println(n + " " +o+ " " +m+ " = " +result);
        
    
  }
  
}