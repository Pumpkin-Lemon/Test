import java.util.Scanner;

public class NTree2 {

    public static void main (String [] args) {
        
       Scanner input = new Scanner(System.in);
       
       
       
       //บอกให้ผู้ใช้ใส่ค่าตัวแปร
       
       System.out.print("โปรดระบุ n: ");
       
       int n = input.nextInt();
       
       
       
       //ตัวเลขที่จะมากขึ้นในแต่ละบรรทัดตามหลัง n
       
       int num = 1;
       
       
       
       
        //เริ่ม loop for

        //จำนวนบรรทัด
        
        for (int i = 1; i <= n; i++) {
            
            
            
            // พิมพ์ตัวเลขจาก 1 ถึง i
            
            for (int j = 1; j <= i; j++) {
                
                
                System.out.print(num + " ");
                
                
                //เพิ่มเลขขึ้นทีละ 1
                
                num++;
            
                
            }
            
            
            
            
            // พิมพ์บรรทัดใหม่
            
            System.out.println();
            
            
        }
                
                
        
        
        //ปิด Scanner
        input.close();
        
        
  }
  
}