// Super
class Vehicle {
    private String vehicleId;
    private String brand;
    private double dailyRate;
    
    public Vehicle (String vehicleId, String brand, double dailyRate) {
        this.vehicleId  = vehicleId;
        this.brand      = brand;
        this.dailyRate  = dailyRate;
        
    }

    
    // Getter
    public String getVehicleId() {
        return vehicleId;
    }
    
    public String getBrand() {
        return brand;
    }
    
    public double getDailyRate() {
        return dailyRate;
    }
    
    public double calculateRentalCost(int days) {
        System.out.println("Rental cost for " +days+ " days: " +dailyRate);
        return dailyRate * days;
    }
   
   @Override 
    public String toString() {
        return String.format("ID: %s, Brand: %s, Daily Rate: %.2f", vehicleId, brand, dailyRate);
    }
}


// Sub
class Car extends Vehicle {
    private int numberOfSeats;
    
    public Car (String vehicleId, String brand, double dailyRate, int numberOfSeats) {
        super(vehicleId, brand, dailyRate);
        this.numberOfSeats  = numberOfSeats;

    }

    // Getter
    public int getNumberOfSeats() {
        return numberOfSeats;
    }
    
    
    @Override
    public String toString() {
        return String.format("%s, Seats: %d", super.toString(), numberOfSeats);
    }
    
    
}




// Test
public class RentalService {
    public static void main(String [] args) {

        
        // Object
        Car c = new Car("C101", "Honda Civic", 55, 5);
        System.out.println(c);
        c.calculateRentalCost(4);
    }
}