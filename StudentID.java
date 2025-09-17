import java.util.Scanner;

public class StudentID {
    
    public static void main(String[] args) {
        
        
        // สร้าง Scanner ในการรับค่าตัวแปร
        Scanner input = new Scanner(System.in);
        
        
        
        // ใส่ค่าตัวแปร
        System.out.print("โปรดใส่รหัสนักศึกษา: ");
        
        String ID = input.nextLine(); // อ่าน String ทั้งบรรทัด
        
        
        
        // Process
        
        if (ID.length() == 10) {
            
            System.out.println("รหัสนักศึกษาถูกต้อง");
            
            
            
        } else {
            
            
            System.out.println("โปรดลองใส่อีกครั้ง");
            
        }
        
        
        //ปิด scanner
        input.close();
        
        
        
    }
    
    
}