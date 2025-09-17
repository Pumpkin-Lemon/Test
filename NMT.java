import java.util.Scanner;

public class NMT {
    
    
    public static void main(String[] args) {
        
        
        Scanner input = new Scanner(System.in);



        // ขอค่าตัวเลข 5 ตัวจากผู้ใช้
        System.out.print("Enter 5 integers: ");
        
        
        
        // รับค่าทั้ง 5 ตัวจากผู้ใช้ในบรรทัดเดียวกัน
        int n1 = input.nextInt();
        int n2 = input.nextInt();
        int n3 = input.nextInt();
        int n4 = input.nextInt();
        int n5 = input.nextInt();



        // ใช้ for loop แสดงตารางสูตรคูณ
        
        for (int i = 1; i <= 5; i++) {
            System.out.print(n1 + " x " + i + " = " + (n1 * i) + "  ");
            System.out.print(n2 + " x " + i + " = " + (n2 * i) + "  ");
            System.out.print(n3 + " x " + i + " = " + (n3 * i) + "  ");
            System.out.print(n4 + " x " + i + " = " + (n4 * i) + "  ");
            System.out.println(n5 + " x " + i + " = " + (n5 * i));
        }


        //ปิด scanner
        input.close();


    }
    
    
}