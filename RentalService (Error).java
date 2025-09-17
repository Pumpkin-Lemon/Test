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
        return dailyRate * days;
    }
   
   @Override 
    public String toString() {
        return String.format("ID: %s, Brand: %s, Daily Rate: %.2f", String vehicleId, String brand, double dailyRate);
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
    public getNumberOfSeats() {
        return numberOfSeats;
    }
    
    
    @Override
    public String toString() {
        return String.format("ID: %s, Brand: %s, Daily Rate: %.2f, Seats: %d", super.toString(), int numberOfSeats);
    }
    
    
}




// Test
public class RentalService {
    public static void main(String [] args) {

        
        @Override
        public String toString() {
            return String.format("Detail: ID: %s, Brand: %s, Daily Rate: %.2f, Seats: %d, \nRental cost for %d days: %.2f ", super.toString(), Car.toString(), int days, calculateRentalCost().toString());
            
        }
        
        // Object
        Car HondaCivic = new Car("C101", "Honda Civic", 55.00, 5);
        System.out.println(HondaCivic);
        
    }
}