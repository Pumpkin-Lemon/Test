import java.util.Scanner;

public class BMI {
    
    public static void main(String[] args) {
        
        
        // สร้าง Scanner ในการรับค่าตัวแปร
        Scanner input = new Scanner(System.in);
        
        
        
        // ใส่ค่าตัวแปร
        System.out.print("Please enter Weight in KGs: ");
        double weight = input.nextDouble();
        
        
        System.out.print("Please enter Height in centimeters: ");
        double height = input.nextDouble();
        height = height / 100;      //centimeters to meter
        
        double BMI = weight / Math.pow(height,2);
        
        
        // แสดงค่า BMI
        System.out.printf("Your BMI is: %.2f%n", BMI);
        
        
        
        if (BMI < 18.5) {
            System.out.println("Underweight");
        
            
            }
            else if (BMI < 23) {
                System.out.println("Normal");
                
            }
            else if (BMI < 25){
                System.out.println("Overweight");
            
            }
            else if (BMI < 30) {
                System.out.println("Obese");
                
                
        }
        else {
            System.out.println("Extremely obese");
            }
        
        
        
        // ปิด Scanner
        input.close();
        
        
        
    }
    
}