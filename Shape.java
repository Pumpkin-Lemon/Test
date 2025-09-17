// Abstract Class
abstract class Shape {
    
    // Abstract
    abstract double getArea();
    abstract double getPerimeter();
    

        // PrintInfo
        public void printInfo() {
    
            System.out.println("Area: " + getArea());
            System.out.println("Perimeter: " + getPerimeter());
        
        }
    
}



// Extends Circle
class Circle extends Shape {

    private double radius;
        
        
        // Constructor เส้นรัศมีวงกลม
        public Circle(double radius) {
            this.radius = radius;
        }


        // พื้นที่วงกลม
        @Override
        public double getArea() {
            return Math.PI * radius * radius;
        }
        
        
        // เส้นรอบวงกลม
        @Override
        public double getPerimeter() {
            return 2 * Math.PI * radius;
        }
        
}



// Extends Rectangle
class Rectangle extends Shape {

    private double width;
    private double height;
        
        
        // Constructor ความยาว & ความสูง
        public Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }
        
        

        // พื้นที่สี่เหลี่ยมผืนผ้า
        @Override
        public double getArea() {
            return width * height;
        }
        
        // เส้นรอบสี่เหลี่ยมผืนผ้า
        @Override
        public double getPerimeter() {
            return 2 * ( width + height );
        }

}



public class Main {
    
    public static void main(String[] args) {
    
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 7);

        System.out.println("Circle: ");
        circle.printInfo();

        System.out.println("\nRectangle: ");
        rectangle.printInfo();
    
        
    }

    
}