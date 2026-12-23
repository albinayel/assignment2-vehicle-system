public class Driver {
    private String name;
    private String licenseNumber;

    // Constructor
    public Driver(String name, String licenseNumber) {
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    // Method to display driver info
    public void displayDriverInfo() {
        System.out.println("Driver: " + name + " | License: " + licenseNumber);
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }
}