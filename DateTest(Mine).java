class Date {
    
    // Instance Variables 
    private int day;
    private int month;
    private int year;
    
    // Constructor 
    
    public Date() {  // Default constructor
    
    //      day  = 0;
    //      month = 0;
    //      year  = 0;
    
        this(0,0,0);
        
    }
    
    
    public Date (int day) { // สร้าง object ระบุ day ได้ 
    
    //      this.day = day;
    
        this(day,0,0);
    
        
    }
    
    public Date (int day, int month) { // สร้าง object ระบุ day, month ได้ 
    
    //        //this.day = day;
    //        setDay(day);
    //        //this.month = month;
    //        setMonth(month);

            this(day,month,0);
    
        
    }
    
    
    public Date (int day, int month, int year) {
        
        //this.year = year;
        setYear(year);
        
        //this.month = month;
        setMonth(month);
        
        //this.day = day;
        setDay(day);
        
        
    }
    
    public Date (Date date) {
    
        this(date.getDay(),date.getMonth(),date.getYear());
    
    }
    
    
    
    // Setter - Mutator method
    
    // Set ปี
    public void setYear(int year) {
    
            if (year > 0 && year < 9999) {
            
            this.year = year;
            
        
            } 
            
    }
    
    // Set เดือน
    public void setMonth(int month) {
    
        if (month < 13 && month > 0)
        this.month = month;
    
        
    }
    
    // Set วัน
    public void setDay(int day) {
    
        
        // กรณีเดือนกุมภาพันธ์
        boolean isLeap = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
        
        if (month == 2) {
            
            int maxDay = isLeap ? 29 : 28;
            
                if (day > 0 && day <= maxDay) {
                this.day = day;
            
                }
            
        // กรณีเดือน 30 วัน    
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            
            if (day < 31 && day > 0) {
            this.day = day;
    
            }
            
        // กรณีเดือน 31 วัน    
        } else if (month > 0 && month < 13) {
            
            if (day < 32 && day > 0) {
            this.day = day;
            
            }
        
        }
    
    }
    
    // Getter - Accessor method
    
    public int getYear() {
    
        return year;
    }
    
    
    public int getMonth() {
    
        return month;
    }
    
    
    public int getDay() {
    
        return day;
    }
    
    
    
    
    
    @Override
    public String toString() {
    
        return String.format("%02d/%02d/%04d",day,month,year);
    }

}

public class DateTest {
    
    
    public static void main(String[] args) {
        
        Date date = new Date (20, 6, 2022);
        System.out.println(date.toString());
        
        Date BirthDay = new Date (23, 11, 2005);
        System.out.println(BirthDay.toString());
        
        Date WrongDate = new Date (40, 22, 10000);
        System.out.println(WrongDate.toString());
        

    }
    
}