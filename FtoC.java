public class FtoC {
    
    public static void main(String [] args){
        
        //ประกาศตัวแปร และ ใส่ค่าให้กับตัวแปร
        double f = 80.6;
        
        //คำนวณค่า c จาก f
        double c = (f - 32) * 5.0/9;
        
        //Output ส่งค่าออก
        System.out.println("Now: " +Math.round(c)+ " Celsius ");
    }
}