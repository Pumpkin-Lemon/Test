import java.util.Scanner;

public class G2_2_2 {
    
    public static void main (String [] args) {
        
       Scanner input = new Scanner(System.in);
       
       
       //ให้ผู้ใช้ใส่ค่าตัวแปร และเครื่องหมาย
       
        System.out.print("โปรดใส่ตัวอักษร(a - z): ");
        char letter = input.next().charAt(0);
        
        
        String result = switch (letter) {
            
            
            case 'a', 'e', 'i', 'o', 'u' -> "เป็นสระ";
       
           //จะเขียนให้ default เป็นสระไปเลยก็ได้เหมือนกัน ถ้าขี้เกียจอ่ะนะ เพราะข้อนี้เขาไม่ได้กำหนดอะไรเยอะ
            case 'b', 'c', 'd', 'f', 'g', 'h', 'j', 'k', 'l', 'm', 'n', 'p', 'q', 'r', 's', 't', 'v', 'w', 'x', 'y', 'z' -> "เป็นตัวอักษร";
            
            
            
            
            default -> "ไม่มีตัวอักษรดังกล่าว";
        
        };
        
        
        
        //Output
        System.out.println(result);
    
        
        
        //ปิด scanner
        input.close();
    
    
  }
  
  
}