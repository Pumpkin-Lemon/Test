import java.util.Scanner;

public class StringInput {
    
    public static void main (String args[]) {
        
        
        System.out.println("Simple Arithmetic Calculator");
        
        
        //Input
        
        Scanner input = new Scanner(System.in);
        
        
        System.out.print("Text1: ");
        String text1 = input.next();        //Hello
        input.nextLine();
        
        
        System.out.print("Text2: ");
        String text2 = input.nextLine();    //World
        
        
        //Output
        
        System.out.println(text1 + text2);
        
        
  }
  
}