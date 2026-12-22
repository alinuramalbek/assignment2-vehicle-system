import java.util.Objects;

public abstract class Vehicle {
    protected final String brand;
    private final int year;
    private final DriverAssignment assignment = new DriverAssignment();

    protected Vehicle(String brand, int year) {
        this.brand = Objects.requireNonNull(brand, "brand");
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Vehicle: " + brand + " (" + year + ")");
    }

    public final void assignDriver(Driver driver) {
        assignment.driver = Objects.requireNonNull(driver, "driver");
    }

    // Package access lets the fleet code check whether two vehicles share a driver.
    final Driver getDriver() {
        return assignment.driver;
    }

    public final void displayDriverInfo() {
        assignment.display();
    }

    // Each vehicle owns its assignment. The driver can work with several vehicles.
    private static final class DriverAssignment {
        private Driver driver;

        private void display() {
            if (driver == null) {
                System.out.println("Driver: unassigned");
            } else {
                driver.displayDriverInfo();
            }
        }
    }
}
