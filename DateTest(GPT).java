class Date implements Comparable<Date> { // เพิ่ม: implements Comparable เพื่อเปรียบเทียบได้
    private final int day;   // ปรับ: ใช้ final เพื่อให้ immutable
    private final int month;
    private final int year;


    // ปรับ: ใช้ constructor เดียว และ validate ค่าในนี้แทนการใช้ set-method
    public Date(int day, int month, int year) {
        if (!isValidYear(year)) {  // เพิ่ม
            throw new IllegalArgumentException("ปีไม่ถูกต้อง: " + year);
        }
        if (!isValidMonth(month)) { // เพิ่ม
            throw new IllegalArgumentException("เดือนไม่ถูกต้อง: " + month);
        }
        if (!isValidDay(day, month, year)) { // เพิ่ม
            throw new IllegalArgumentException("วันไม่ถูกต้อง: " + day);
        }
        this.day = day;
        this.month = month;
        this.year = year;
    }


    // เพิ่ม: ตรวจสอบปีให้อยู่ในช่วง 1-9999
    private static boolean isValidYear(int year) {
        return year > 0 && year < 10000;
    }

    // เพิ่ม: ตรวจสอบว่าเดือนอยู่ในช่วง 1-12
    private static boolean isValidMonth(int month) {
        return month >= 1 && month <= 12;
    }

    // เพิ่ม: ตรวจสอบปีอธิกสุรทิน
    private static boolean isLeapYear(int y) {
        return (y % 400 == 0) || (y % 4 == 0 && y % 100 != 0);
    }

    // เพิ่ม: คืนจำนวนวันในแต่ละเดือน โดยตรวจ leap year ด้วย
    private static int daysInMonth(int m, int y) {
        int[] daysInMonth = {0,31,28,31,30,31,30,31,31,30,31,30,31};
        if (m == 2 && isLeapYear(y)) {
            return 29;
        }
        return daysInMonth[m];
    }

    // เพิ่ม: เช็กว่าวันถูกต้องหรือไม่
    public static boolean isValidDay(int day, int month, int year) {
        if (!isValidMonth(month)) return false;
        return day >= 1 && day <= daysInMonth(month, year);
    }

    // Getter (ไม่เปลี่ยนแปลง)
    public int getDay() { return day; }
    public int getMonth() { return month; }
    public int getYear() { return year; }

    // เพิ่ม: เปรียบเทียบลำดับของวันที่
    @Override
    public int compareTo(Date other) {
        if (this.year != other.year)
            return this.year - other.year;
        if (this.month != other.month)
            return this.month - other.month;
        return this.day - other.day;
    }

    // เพิ่ม: ตรวจสอบว่าทั้งวัน เดือน ปี เท่ากันหรือไม่
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Date other = (Date) obj;
        return day == other.day && month == other.month && year == other.year;
    }

    // เพิ่ม: สร้าง hashCode สำหรับใช้กับ HashMap/HashSet
    @Override
    public int hashCode() {
        return day + month * 31 + year * 372;
    }

    // เพิ่ม: เพิ่มจำนวนวันเข้าไปในวันที่ปัจจุบัน แล้วคืนเป็น object ใหม่
    public Date addDays(int n) {
        int serial = toSerialDay();
        serial += n;
        return fromSerialDay(serial);
    }

    // เพิ่ม: แปลงวันที่เป็นเลขลำดับวัน (serial day)
    private int toSerialDay() {
        int totalDays = day;
        for (int i = 1; i < month; i++) {
            totalDays += daysInMonth(i, year);
        }
        totalDays += 365 * (year - 1);
        totalDays += countLeapYears(year - 1);
        return totalDays;
    }

    // เพิ่ม: แปลงจาก serial day กลับเป็น Date object
    private static Date fromSerialDay(int serial) {
        if (serial <= 0) {
            throw new IllegalArgumentException("วันที่น้อยกว่าขั้นต่ำที่รองรับ");
        }

        int y = 1;
        while (true) {
            int daysInYear = isLeapYear(y) ? 366 : 365;
            if (serial <= daysInYear) break;
            serial -= daysInYear;
            y++;
        }

        int m = 1;
        while (true) {
            int dim = daysInMonth(m, y);
            if (serial <= dim) break;
            serial -= dim;
            m++;
        }
        int d = serial;
        return new Date(d, m, y);
    }

    // เพิ่ม: นับจำนวน leap year ก่อนปีที่กำหนด
    private static int countLeapYears(int y) {
        return y / 4 - y / 100 + y / 400;
    }

    // toString (เหมือนเดิม)
    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", day, month, year);
    }
}


public class DateTest {
    
    public static void main(String[] args) {
        
        
        // เปลี่ยนใช้ try catch
        try {
            Date date = new Date(20, 6, 2022);
            System.out.println(date.toString());
            
            Date BirthDay = new Date(23, 11, 2005);
            System.out.println(BirthDay.toString());
            
            // Corrected date with valid values
            Date validDate = new Date(31, 12, 9999); // Using maximum valid values
            System.out.println(validDate.toString());
            
            
        } catch (IllegalArgumentException e) {
            
            System.out.println("Error: " + e.getMessage());
        
            
        }
    
    }
    
}