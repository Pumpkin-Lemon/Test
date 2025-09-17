public class Quadratic {
    
    public static void main(String [] args){
        
        //ประกาศตัวแปร
        int a = 1, b = 3, c = -4;
        
        //Process คำนวณ
        double x1 = (-b + Math.sqrt(Math.pow(b,2) - (4 * a * c))) / 2 * a;
        double x2 = (-b - Math.sqrt(Math.pow(b,2) - (4 * a * c))) / 2 * a;
        
        //Output ส่งค่าออก
        System.out.println(x1);
        System.out.println(x2);
    }
}