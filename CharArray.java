import java.util.Scanner;

public class CharArray {

    public static void main(String args[]) {

    Scanner input = new Scanner (System.in);


    // รับค่าตัวแปร
    System.out.print("Please input text: ");
    String text = input.nextLine();
    
    
    //Text Char Array
    char [] tca = text.toCharArray();
    
    
    //เงื่อนไช
    for (char i: tca) {
    
        if (!Character.isWhitespace(i))
    
        System.out.println(i);
        
    }
    
    
    
    // Version 2 Full!
    //for (int i = 0; i < tca.length; i++) {
        
    //    if (!Character.isWhitespace(tca[i]))
        
    //    System.out.println(tca[i]);
        
    //}
    
    
    
    // ปิด Scanner
    input.close();
    
    
    
    }
  
  
}