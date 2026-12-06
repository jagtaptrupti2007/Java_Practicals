// Car inherits Vehicle
public class Car extends Vehicle {
    int numberOfDoors;
    public Car(String brand, String model, int year, int doors) {
        super(brand, model, year);
        this.numberOfDoors = doors;
    }
    // Method overriding
    @Override
    public void displayDetails() {
        System.out.println("\n--- CAR DETAILS ---");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}
