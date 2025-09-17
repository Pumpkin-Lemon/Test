import java.util.Scanner;

public class G3_2_2_Fixed {

    public static void main (String [] args) {
        
       Scanner input = new Scanner(System.in);
       
       
       
       //บอกให้ผู้ใช้ใส่ค่าตัวแปร
       
       System.out.print("โปรดใส่หมายเลขเดือน: ");
       
       int month = input.nextInt();
       
       
       String result = switch (month) {
           
           case 1, 3, 5, 7, 8, 10, 12 -> "31";
           
           case 2 -> "28 - 29";
           
           case 4, 6, 9, 11 -> "30";
           
           
           default -> "ไม่มีเดือนดังกล่าว";
           
       };
       
       
       
       //Output
       
       System.out.println(result);
       
       
       
       //ปิด scanner
       input.close();
       
    }
}