import java.util.Scanner;

public class PrimeNumber {
    
    public static void main (String [] args) {
        
       Scanner input = new Scanner(System.in);
       
       
       //ให้ผู้ใช้ใส่ค่าตัวเลข
       
        System.out.print("Enter a number: ");
      
        int n = input.nextInt();
       
       
        boolean IsPrime = true;
       
       
       
       //ตรวจการเป็นจำนวนเฉพาะ
       
        if (n <= 1) {                       
           
           IsPrime = false;                 //จำนวนที่น้อยกว่าหรือเท่ากับ 1 ไม่นับเป็นจำนวนเฉพาะ
       
            
            
        }
        else {
       
            for (int i = 2; i <= Math.sqrt(n); i++) {
                
                
                if (n % i == 0) {
                    
                    IsPrime = false;        // ถ้ามีตัวหารอื่น แสดงว่าไม่เป็นจำนวนเฉพาะ
                    
                    break;                  // ออกจากลูปเมื่อเจอตัวหาร
            
        }
           
        }
       
        }

            // แสดงผลลัพธ์
            
            if (IsPrime) {
                
                System.out.println("This is a prime number.");
            
                
            } 
            else {
                
                System.out.println("Not a prime number.");
                
        }
        
        
        //ปิด scanner
        input.close();


    }

}