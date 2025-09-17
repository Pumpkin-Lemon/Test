import java.util.Scanner;

public class SimpleCalculator {
    
    public static void main (String args[]) {
        
        
        System.out.println("Simple Arithmetic Calculator");
        
        
        //Input
        
        Scanner input = new Scanner(System.in);
        
        
        System.out.print("Enter the first number: ");
        double n1 = input.nextDouble();
        
        
        System.out.print("Enter the second number: ");
        double n2 = input.nextDouble();
        
        
        System.out.print("Enter an operator (+, -, *, /, ^): ");
        char s = input.next().charAt(0);                           // "+" --> '+' เปลี่ยน String เป็น Char
            
        double result = switch (s) {
            
            
            case '+' -> n1 + n2;
       
            case '-' -> n1 - n2;
            
            case '*' -> n1 * n2;
            
            case '/' -> n1 / n2;
            
            case '^' -> Math.pow(n1, n2) ;
            
            default -> throw new IllegalArgumentException("Invalid Operator");
        
        };
        
        
        
        //Output
        System.out.println(n1 + " " +s+ " " +n2+ " = " +result);
        
    
  }
  
}