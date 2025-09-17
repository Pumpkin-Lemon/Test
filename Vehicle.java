// Interface
interface Vehicle {
    
    // Abstract
    void startEngine();
    void stopEngine();
    int getNumberOfWheels();
}



// Implement Car
class Car implements Vehicle {

    @Override
    public void startEngine() {
        System.out.println("เสียงของการสตาร์ทรถ");
    }

    @Override
    public void stopEngine() {
        System.out.println("เสียงของการดับรถ");
    }

    @Override
    public int getNumberOfWheels() {
        return 4;
    }
    
}



// Implement Motorcycle 
class Motorcycle implements Vehicle {

    @Override
    public void startEngine() {
        System.out.println("เสียงของการสตาร์ทมอเตอรไซต์");
    }

    @Override
    public void stopEngine() {
        System.out.println("เสียงของการดับมอเตอร์ไซต์");
    }

    @Override
    public int getNumberOfWheels() {
        return 2;
    }
    
}



public class Main {
    
    public static void main(String[] args) {
    
        Vehicle car = new Car();
        Vehicle motorcycle = new Motorcycle();
        
        
        // Car
        // สตาร์ทเครื่องยนต์รถยนต์
        car.startEngine();
        
        System.out.println("Car has " + car.getNumberOfWheels() + " wheels");
        
        
        // ดับเครื่องยนต์รถยนต์
        car.stopEngine();
        
        
        // Motorcycle
        // สตาร์ทเครื่องยนต์มอเตอร์ไซต์
        motorcycle.startEngine();
        
        System.out.println("Motorcycle has " + motorcycle.getNumberOfWheels() + " wheels");
        
        
        // ดับเครื่องยนต์มอเตอร์ไซต์
        motorcycle.stopEngine();
    
        
    }

    
}
