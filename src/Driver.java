import java.util.Objects;

public final class Driver {
    private final String name;
    private final String licenseNumber;

    public Driver(String name, String licenseNumber) {
        this.name = Objects.requireNonNull(name, "name");
        this.licenseNumber = Objects.requireNonNull(licenseNumber, "licenseNumber");
    }

    public void displayDriverInfo() {
        System.out.println("Driver: " + name + " | License: " + licenseNumber);
    }
}
