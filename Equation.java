public class Equation {
    public static void main (String [] args) {
        
        //ประกาศตัวแปร และใส่ค่าให้กับตัวแปร
        double A = 5, B = 11, C = 99, D = 29, E = 8, F = 1, G = 5.5, H = 3;

        // process - แก้สมการ
        //A = 5, B = 11, C = 99, D = 29, E = 8, F = 1, G = 5.5, H = 3
        double result = A + B * C / (D * E) - (F + G) - H;

        //ส่งค่าออกมา (Output)
        System.out.print(result);
    }
}