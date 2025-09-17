// Superclass
class Vehicle {
    protected String brand;
    protected int year;


    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }


    public void move() {
        System.out.println("Vehicle is moving.");
    }
}



// Car (sub Vehicle)
class Car extends Vehicle {
    protected int numDoors;


    public Car(String brand, int year, int numDoors) {
        super(brand, year);
        this.numDoors = numDoors;
    }


    public void honk() {
        System.out.println("Car horn goes beep!");
    }
}



// Motorcycle (sub Vehicle)
class Motorcycle extends Vehicle {
    private boolean hasSidecar;


    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }


    public void revEngine() {
        System.out.println("Motorcycle engine revs!");
    }
}



// ElectricCar (sub Car)
class ElectricCar extends Car {
    private double batteryCapacity;


    public ElectricCar(String brand, int year, int numDoors, double batteryCapacity) {
        super(brand, year, numDoors);
        this.batteryCapacity = batteryCapacity;
    }


    public void charge() {
        System.out.println("Electric car is charging.");
    }
}



// SportCar (sub Car)
class SportsCar extends Car {
    private int maxSpeed;


    public SportsCar(String brand, int year, int numDoors, int maxSpeed) {
        super(brand, year, numDoors);
        this.maxSpeed = maxSpeed;
    }


    public void turboBoost() {
        System.out.println("Sports car turbo boost!");
    }
}



// TestVehicle
public class TestVehicle {
    
    public static void main(String[] args) {
        
        
        // ElectricCar
        ElectricCar tesla = new ElectricCar("Tesla", 2022, 4, 75.0);
        tesla.move();
        tesla.honk();
        tesla.charge();


        // SportsCar
        SportsCar ferrari = new SportsCar("Ferrari", 2023, 2, 320);
        ferrari.move();
        ferrari.honk();
        ferrari.turboBoost();


        // Motorcycle
        Motorcycle yamaha = new Motorcycle("Yamaha", 2021, false);
        yamaha.move();
        yamaha.revEngine();
    }
}
