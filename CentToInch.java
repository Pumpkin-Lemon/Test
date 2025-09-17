public class CentToInch { 
 public static void main (String args[]) { 
     
  //กำหนดค่าเซนติเมตร
  double centimeter = 3.34;
  
  //การแปลงหน่วยเซนติเมตรเป็นนิ้ว
  double inches = centimeter*0.393701;
 
 //แสดงผลลัพธ์
 System.out.println("จากการแปลง " + centimeter + " เซนติเมดร จะได้ " + inches +" นิ้ว");
 
 }
}