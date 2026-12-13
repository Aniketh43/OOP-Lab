package Energy;

// Abstract parent class
abstract class EnergySource {
    int sourceId;
    String sourceName;
    double energyGenerated; // in kWh

    // Constructor to initialize common details
    EnergySource(int sourceId, String sourceName, double energyGenerated) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

    // Abstract method to be implemented by subclasses
    abstract double calculateEfficiency();

    // Concrete method to display source details and efficiency
    void displayDetails() {
        System.out.println("Source ID: " + sourceId);
        System.out.println("Source Name: " + sourceName);
        System.out.println("Energy Generated: " + energyGenerated + " kWh");
        System.out.printf("Efficiency: %.2f%%\n", calculateEfficiency());
        System.out.println("----------------------------------------");
    }
}

// Derived class 1: SolarEnergy
class SolarEnergy extends EnergySource {
    SolarEnergy(int sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

    @Override
    double calculateEfficiency() {
        return (energyGenerated / 5000.0) * 100.0;
    }
}

// Derived class 2: WindEnergy
class WindEnergy extends EnergySource {
    WindEnergy(int sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

    @Override
    double calculateEfficiency() {
        return (energyGenerated / 8000.0) * 100.0;
    }
}

public class Main {
    public static void main(String[] args) {
        // Parent class reference for dynamic method dispatch
        EnergySource source;

        // Pointing reference to a SolarEnergy object
        source = new SolarEnergy(101, "Rooftop Solar Array", 3750.0);
        System.out.println("--- Solar Energy Report ---");
        source.displayDetails();

        // Reassigning the same reference to a WindEnergy object
        source = new WindEnergy(202, "Coastal Wind Turbine", 6400.0);
        System.out.println("--- Wind Energy Report ---");
        source.displayDetails();
    }
}
