public class BMI {
    
    public static void main(String [] args){
        
        //ประกาศตัวแปร และ ใส่ค่าให้กับตัวแปร
        double w = 70.555;  //น้ำหนัก
        double h = 1.75;    //ส่วนสูง (เมตร)
        double bmi = w/Math.pow(h,2);
        
        
        //Output ส่งค่าออก
        System.out.println("ค่าที่ได้: " +bmi);
    }
}