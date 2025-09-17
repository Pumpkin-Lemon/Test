import java.util.Scanner;

public class Username {

    public static void main(String[] args) {
            
            
        Scanner input = new Scanner (System.in);
        
        
        System.out.println("โปรดกรอก Username เพื่อทำการสมัครบริการ");
        
        
        // ทำการใส่ username ครั้งแรก
        String username1 = input.nextLine();
        System.out.println("โปรดกรอก Username อีกครั้ง เพื่อทำการสมัครบริการ");
  
        
        // ทำการใส่ username อีกครั้งเพื่อยืนยัน
        String username2 = input.nextLine();
        
        
        /// ถ้า username1 กับ username2 มีค่าเท่ากัน
        if (username1.equals(username2)) { 
        
        
            System.out.println("Success");
            
            
        }
        else System.out.println ("Failed Please re-enter again!");   
  
  
  
        // ปิด Scanner
        input.close();


    }
  
    
}