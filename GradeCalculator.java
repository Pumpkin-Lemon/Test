import java.util.Scanner;

public class GradeCalculator {
    
    public static void main(String[] args) {
        
        
        // สร้าง Scanner ในการรับค่าตัวแปร
        Scanner input = new Scanner(System.in);
        
        
        
        // ใส่ค่าตัวแปร
        System.out.print("Enter the score (0-100): ");
        double score = input.nextDouble();
        
    
        
        // แสดงค่า Grade
      
        if (score < 60) {
            System.out.println("Grade: F");
        
            
            }
            else if (score < 70) {
                System.out.println("Grade: D");
                
            }
            else if (score < 80){
                System.out.println("Grade: C");
            
            }
            else if (score < 85) {
                System.out.println("Grade: B");
                
                
        }
        else {
            System.out.println("Grade: A");
            }
        
        
        
        // ปิด Scanner
        input.close();
        
        
        
    }
    
}