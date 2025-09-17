import java.util.Scanner;

public class Split {

    public static void main(String args[]) {

    Scanner input = new Scanner (System.in);



    // รับค่าตัวแปร
    System.out.print("Please input your phone number: ");
    
    
    //ลบช่องว่างและขีด
    String PhoneNumber = input.nextLine().replaceAll("[\\s-]+", "");
    
    //  \\s     = ช่องว่างทุกชนิด (space, tab, newline)
    //  -       = ขีดกลาง
    //  []      = กลุ่มที่รวมเงื่อนไข
    //  +       = หนึ่งตัวหรือมากกว่านั้น
    

    System.out.print(PhoneNumber);
    
    
    // ปิด Scanner
    input.close();
    
    
    
    }
  
  
}