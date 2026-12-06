public class Main {
    public static void main(String[] args) {
        System.out.println("VEHICLE MANAGEMENT SYSTEM");
        // Dynamic Method Dispatch
        Vehicle[] vehicles = new Vehicle[3];
        vehicles[0] = new Car("Toyota", "Innova", 2024, 4);
        vehicles[1] = new Bike("Honda", "Shine", 2023, 125);
        vehicles[2] = new Truck("Tata", "Prima", 2022, 15.5);
        // Display vehicle details
        for (int i = 0; i < vehicles.length; i++) {
            vehicles[i].displayDetails();
        }
        System.out.println("\nVehicle Details Displayed Successfully!");
    }
}
