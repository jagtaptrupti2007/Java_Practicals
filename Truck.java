// Truck inherits Vehicle
public class Truck extends Vehicle {
    double loadCapacity;
    public Truck(String brand, String model, int year, double capacity) {
        super(brand, model, year);
        this.loadCapacity = capacity;
    }
    // Method overriding
    @Override
    public void displayDetails() {
        System.out.println("\n--- TRUCK DETAILS ---");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Load Capacity: " + loadCapacity + " Tons");
    }
}
