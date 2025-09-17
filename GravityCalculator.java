public class GravityCalculator {
    public static void main(String[] arguments) {
        
        //กำหนดค่า
        double a = -9.81; //ค่าความเร่งแรงโน้มถ่วง
        double t = 10.0; //เวลา
        double vi = 0.0; //ความเร็วเริ่มต้น
        double xi = 0.0; //ตำแหน่งเริ่มต้น
        
        //คำนวณระยะทาง
        double x_t = 0.5 * a * Math.pow(t,2) + vi * t + xi;
        
        //ผลลัพธ์
        System.out.println("The object's position after " + t +" seconds is " + x_t + " m.");
    }
} 