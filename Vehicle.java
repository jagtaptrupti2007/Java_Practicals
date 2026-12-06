// Abstract base class
public abstract class Vehicle {
    String brand;
    String model;
    int year;
    // Constructor
    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }
    // Abstract method
    public abstract void displayDetails();
}


