import java.util.Objects;

public abstract class Vehicle {
    protected final String brand;
    private final int year;

    protected Vehicle(String brand, int year) {
        this.brand = Objects.requireNonNull(brand, "brand");
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Vehicle: " + brand + " (" + year + ")");
    }
}
