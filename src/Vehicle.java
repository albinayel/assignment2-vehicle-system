public abstract class Vehicle {
    protected String brand;
    protected int year;
    protected Driver driver; // Association: each Vehicle has a Driver

    // Constructor
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // Abstract methods (must be implemented by subclasses)
    public abstract void startEngine();
    public abstract void stopEngine();

    // Concrete method shared by all vehicles
    public void displayInfo() {
        System.out.println("Brand: " + brand + " | Year: " + year);
    }

    // Assign a driver to this vehicle
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }

    // Safe null-checked display of the driver
    public void displayDriver() {
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("Driver: Not assigned");
        }
    }
}