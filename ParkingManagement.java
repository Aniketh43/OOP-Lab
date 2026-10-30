// 1. Interface defining the contract for parking charge operations
interface ParkingCharge {
    void calculateAndCharge();
    void displayDetails();
}

// 2. Base Class to store common vehicle details
class VehicleParking {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;
    double totalCharge;

    public VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
        this.totalCharge = 0.0;
    }

    // Helper method to display common information
    public void showBaseDetails() {
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours + " hours");
    }
}

// 3. Concrete class for Two Wheeler implementing ParkingCharge
class TwoWheeler extends VehicleParking implements ParkingCharge {
   
    public TwoWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Two Wheeler", parkingHours);
    }

    // Rate: 20 per hour for 1st 2 hours, 10 per hour next
    @Override
    public void calculateAndCharge() {
        if (parkingHours <= 2) {
            totalCharge = parkingHours * 20;
        } else {
            totalCharge = (2 * 20) + ((parkingHours - 2) * 10);
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("\n--- TWO WHEELER PARKING RECEIPT ---");
        showBaseDetails();
        System.out.println("Total Charge   : Rs. " + totalCharge);
    }
}

// 4. Concrete class for Car implementing ParkingCharge
class Car extends VehicleParking implements ParkingCharge {

    public Car(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Car", parkingHours);
    }

    // Rate: 50 per hour for 1st 2 hours, 30 per hour next
    @Override
    public void calculateAndCharge() {
        if (parkingHours <= 2) {
            totalCharge = parkingHours * 50;
        } else {
            totalCharge = (2 * 50) + ((parkingHours - 2) * 30);
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("\n--- CAR PARKING RECEIPT ---");
        showBaseDetails();
        System.out.println("Total Charge   : Rs. " + totalCharge);
    }
}

// 5. Main Class to demonstrate Runtime Polymorphism
public class ParkingManagement {
    public static void main(String[] args) {
        // Using the interface reference to achieve Runtime Polymorphism
        ParkingCharge parkingRef;

        // Pointing to a TwoWheeler object
        parkingRef = new TwoWheeler("MH-12-AB-1234", 5);
        parkingRef.calculateAndCharge(); // Dynamically binds to TwoWheeler's method
        parkingRef.displayDetails();     // Dynamically binds to TwoWheeler's method

        // Pointing to a Car object
        parkingRef = new Car("DL-03-XY-9876", 4);
        parkingRef.calculateAndCharge(); // Dynamically binds to Car's method
        parkingRef.displayDetails();     // Dynamically binds to Car's method
    }
}