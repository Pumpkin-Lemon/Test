class Person {
    private String name;
    private String address;
    public Person(String name, String address) {
    System.out.println("Invoke Person(String name, String address)");
         this.name = name;
         this.address = address;
    }
    public String getName() {
           return name;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String toString () {
    return String.format("Person[name=%s,address=%s]",name,address);
    }
}


class Student extends Person {
    private String program;
    private int year;
    private double fee;
    public Student(String name, String address, String program, int year, double fee) {
        super(name,address);
        this.program = program;
        this.fee=fee;
        this.year=year;
         System.out.println("Invoke Student(String name, String address, String program, int year, double fee)");
    }
    public String getProgram() {
        return program;
    }
    public void setProgram(String program) {
        this.program = program;
    }
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public double getFee() {
        return fee;
    }
    public void setFee(double fee) {
        this.fee = fee;
    }
    public String toString () {
    return String.format("Student[%s,program=%s,year=%d,fee=%.2f]", super.toString(), program,year,fee);
    }
}

class Staff extends Person{
    private String school;
    private double pay;
    public Staff(String name, String address, String school, double pay) {
    super(name,address);
    this.school=school;
    this.pay=pay;
    System.out.println("Invoke Staff(String name, String address, String school, double pay)");
    }


    public String getSchool() {
        return school;
    }
    public void setSchool(String school) {
        this.school = school;
    }
    public double getPay() {
        return pay;
    }
    public void setPay(double pay) {
        this.pay = pay;
    }
    public String toString () {
            return String.format("Staff[%s],school=%s,pay=%f]",super.toString(), school,pay);
    }
}


public class TestRun {
    public static void main(String[] args) {
        
        // Person
        System.out.println("========Person ============================");
        Person lm = new Person("Leonard Mitchell", "Unit 7 Pinster Street, Backlund");
        System.out.println(lm);
        
        
        // Staff
        System.out.println("========Staff 1 ============================");
        Staff ck = new Staff("Chanakarn Kingkaew", "85/1 PIM Nonthaburi", "PIM", 1000000);
        System.out.println(ck);
        
        System.out.println("========Staff 2 ============================");
        Staff km = new Staff("Klein Morretti", "85/1 PIM Nonthaburi", "PIM", 10000000);
        System.out.println(km);
        
        
        // Student
        System.out.println("========Student #1 ============================");
        Student ah = new Student("Audrey Hall", "85/1 PIM Nonthaburi", "CAI", 1349, 6000000);
        System.out.println(ah);

        System.out.println("========Student #2 ============================");
        Student aw = new Student("Alger Wilson", "85/1 PIM Nonthaburi", "CAI", 1349, 800000);
        System.out.println(aw);
        
        System.out.println("========Student #3 ============================");
        Student db = new Student("Derrick Berg", "85/1 PIM Nonthaburi", "CAI", 1349, 900000);
        System.out.println(db);
    }
}
