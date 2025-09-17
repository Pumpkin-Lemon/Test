import java.util.Scanner;

public class NTree {

    public static void main (String [] args) {
        
       Scanner input = new Scanner(System.in);
       
       
       
       //บอกให้ผู้ใช้ใส่ค่าตัวแปร
       
       System.out.print("โปรดระบุ n: ");
       
       int n = input.nextInt();
       
       
       
        //เริ่ม loop for
        
        //จำนวนบรรทัด
        
        for (int i = 1; i <= n; i++) {
            
            
            
            // พิมพ์ตัวเลขจาก 1 ถึง i
            
            for (int j = 1; j <= i; j++) {
                
                
                System.out.print(j + " ");
                
            }
            
            
            
            
            // พิมพ์บรรทัดใหม่

            System.out.println();
            
            
        }
                
                
        
        
        //ปิด Scanner
        input.close();
        
        
  }
  
}
