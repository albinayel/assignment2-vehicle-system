public class Main {
    public static void main(String[] args) {
        // 1. Create vehicles
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle bike = new Motorcycle("Honda", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 18.5, 4);

        // 2. Create drivers
        Driver driver1 = new Driver("Alex", "KZ-102938");
        Driver driver2 = new Driver("Dana", "KZ-445566");

        // 3. Assign drivers to vehicles
        // driver1 is associated with both car and bike (aggregation)
        car.setDriver(driver1);
        bike.setDriver(driver1);
        truck.setDriver(driver2);

        // 4. Store all vehicles in a Vehicle array
        Vehicle[] vehicles = {car, bike, truck};

        // 5 & 6. Loop through array and call methods + display driver info
        for (Vehicle v : vehicles) {
            if (v != null) {
                v.startEngine();
                v.displayInfo();
                v.displayDriver();
                v.stopEngine();
                System.out.println("----------------------------------");
            }
        }
    }
}