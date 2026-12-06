// Bike inherits Vehicle
public class Bike extends Vehicle {
    int engineCapacity;
    public Bike(String brand, String model, int year, int cc) {
        super(brand, model, year);
        this.engineCapacity = cc;
    }
    // Method overriding
    @Override
    public void displayDetails() {
        System.out.println("\n--- BIKE DETAILS ---");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Engine Capacity: " + engineCapacity + " CC");
    }
}
