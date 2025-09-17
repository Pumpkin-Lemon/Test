abstract class Shape {
    protected String color;
    protected boolean filled;
    
    
    public Shape() {
        color = null;
        filled = false;
    }
    
    
    public Shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }


    public String getColor() {
        return color;
    }
    
    
    public void setColor(String color) {
        this.color = color;
    }
    
    
    public boolean isFilled() {
        return filled;
    }
    
    
    public void setFilled(boolean filled) {
        this.filled = filled;
    }
    
    
    abstract double getArea();
    abstract double getPerimeter();
    
    
    public String toString() {
        
        // %b = boolean
        if (filled)  {
            return String.format("A Shape with color of %s and filled.", color);
        
            
        } else {
            return String.format("A Shape with color of %s and not filled.", color);
        }
        
    }
}



class Circle extends Shape {
    
    protected double radius;
    
    // Constructor overloading
    public Circle() {
        super();
    }
    
    public Circle(double radius) {
        super();
        this.radius = radius;
    }

    public Circle(String color, boolean filled, double radius) {
        super(color,filled);
        this.radius = radius;
    }
    
    public double getArea() {
        return Math.PI * Math.pow(radius, 2);
    }
    
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
    
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
    
    public String toString() {
        return String.format("A Circle with radius = %.2f, which is a subclass of %s", radius, super.toString());
    }
}



class Rectangle extends Shape {
    protected double width;
    protected double length;
    
    public Rectangle() {
        super();
    }
    
    public Rectangle(double width, double length) {
        super();
        this.width = width;
        this.length = length;
    }

    public Rectangle(String color, boolean filled, double width, double length) {
        super(color,filled);
        this.width = width;
        this.length = length;
    }
    
    public double getWidth() {
        return width;
    }
    
    public void setWidth(double width) {
        this.width = width;
    }
    
    public double getLength() {
        return length;
    }
    
    public void setLength(double length) {
        this.length = length;
    }
    
    public double getArea() {
        return width * length;
    }
    
    public double getPerimeter() {
        return 2 * (width + length);
    }
    public String toString() {
        return String.format("A Rectangle with width = %.2f and length = %.2f, which is a subclass of %s", width, length, super.toString());
        
    }
}



class Square extends Rectangle {
    protected double side;
    
    public Square() {
        super();
    }
    
    public Square(double side) {
        super(side, side);  // width, length = side
    }

    public Square(String color, boolean filled, double side) {
        super(color, filled, side, side);
    }
    
    public double getSide() {
        return side;
    }
    
    public void setSide(double side) {
        this.side = side;
    }
    
    public double getArea() {
        return Math.pow(side, 2);
    }
    
    public double getPerimeter() {
        return 4 * side;
    }
    
    public String toString() {
        return String.format("A Square with side = %.2f, which is a subclass of %s", side, super.toString());
        
    }
    
}




public class Main { 
    // Test Class, Main Class, Driver Class
    
    public static void main (String[] args) {
        
        Shape c = new Circle("Blue", true, 5.0);
        System.out.println(c);
        
        Shape ba = new Circle("Red", false, 5.0);
        System.out.println(ba);
        
        Shape d = new Circle("Blue", true, 5.0);
        System.out.println(d);
        System.out.println(c.equals(d));
        
        System.out.println(c == ba); // reference ไปที่เดียวกันหรือไม่
        System.out.println(c.equals(ba)); // content ใน Object เท่ากัน
    }
    
}