import java.util.Scanner;

public class StringFormat {

    public static void main(String args[]) {

    Scanner input = new Scanner (System.in);



    // รับค่าตัวแปร
    System.out.print("Input your name: ");
    String text = input.nextLine();
    
    
    
    // trim -> toLowerCase -> toUpperCase
    text = text.trim().toLowerCase();
    
    
    
   // split String -> String []
   String [] ta = text.split(" ");
   // {"naru", "von", "ejellan"}
    
    
    
    for (int i = 0; i < ta.length; i++) {
        
        System.out.print(Character.toUpperCase(ta[i].charAt(0)) + ta[i].substring(1) + " ");
    }
    
    
    // ปิด Scanner
    input.close();
    
    
    
    }
  
  
}