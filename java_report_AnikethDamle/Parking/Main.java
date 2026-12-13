package Parking;

// Interface defining parking operations
interface ParkingCharge {
    double calculateCharge();

    void displayParkingDetails();
}

// Base class holding common vehicle parking details
class VehicleParking {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;

    VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}

// Derived class 1: TwoWheeler
class TwoWheeler extends VehicleParking implements ParkingCharge {
    TwoWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Two-Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 0) {
            return 0;
        } else if (parkingHours <= 2) {
            return parkingHours * 20.0;
        } else {
            return (2 * 20.0) + ((parkingHours - 2) * 10.0);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours + " hrs");
        System.out.println("Total Charge   : Rs. " + calculateCharge());
        System.out.println("----------------------------------------");
    }
}

// Derived class 2: FourWheeler
class FourWheeler extends VehicleParking implements ParkingCharge {
    FourWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Four-Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 0) {
            return 0;
        } else if (parkingHours <= 2) {
            return parkingHours * 50.0;
        } else {
            return (2 * 50.0) + ((parkingHours - 2) * 30.0);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours + " hrs");
        System.out.println("Total Charge   : Rs. " + calculateCharge());
        System.out.println("----------------------------------------");
    }
}

public class Main {
    public static void main(String[] args) {
        // Interface reference for runtime polymorphism
        ParkingCharge parking;

        // Pointing reference to a TwoWheeler object (5 hours -> 40 + 30 = 70)
        parking = new TwoWheeler("KA-01-AB-1234", 5);
        System.out.println("--- Two-Wheeler Parking Receipt ---");
        parking.displayParkingDetails();

        // Reassigning the same reference to a FourWheeler object (4 hours -> 100 + 60 =
        // 160)
        parking = new FourWheeler("KA-05-XY-9876", 4);
        System.out.println("--- Four-Wheeler Parking Receipt ---");
        parking.displayParkingDetails();
    }
}
