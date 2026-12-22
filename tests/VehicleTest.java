import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class VehicleTest {
    public static void main(String[] args) {
        checkVehicle(new Car("Ford", 2019, 2, "petrol"),
                "Ford car: petrol engine started.", "Vehicle: Ford (2019)",
                "Doors: 2 | Fuel: petrol", "Ford car: engine stopped.");
        checkVehicle(new Motorcycle("Honda", 2024, false),
                "Honda motorcycle: engine started.", "Vehicle: Honda (2024)",
                "Sidecar: no", "Honda motorcycle: engine stopped.");
        checkVehicle(new Truck("MAN", 2018, 8.5, 2),
                "MAN truck: diesel engine started.", "Vehicle: MAN (2018)",
                "Payload: 8.5 t | Axles: 2", "MAN truck: diesel engine stopped.");
        checkVehicle(new ElectricCar("Kia", 2025, 5, 64),
                "Kia electric car: motor ready.", "Vehicle: Kia (2025)",
                "Doors: 5 | Fuel: electric", "Battery: 64 kWh", "Kia electric car: motor off.");
        testDrivers();
        testMain();
        System.out.println("All vehicle tests passed.");
    }

    private static void checkVehicle(Vehicle vehicle, String... expected) {
        String output = capture(() -> {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
        });
        check(output.equals(String.join("\n", expected)), "Unexpected vehicle output:\n" + output);
    }

    private static void testDrivers() {
        Vehicle car = new Car("Ford", 2019, 2, "petrol");
        Vehicle truck = new Truck("MAN", 2018, 8.5, 2);
        Driver shared = new Driver("Sam", "TEST-1");
        check(capture(car::displayDriverInfo).equals("Driver: unassigned"), "Unassigned driver");
        car.assignDriver(shared);
        truck.assignDriver(shared);
        check(car.getDriver() == shared && truck.getDriver() == shared, "Driver identity");
        car.assignDriver(new Driver("Alex", "TEST-2"));
        check(truck.getDriver() == shared, "Reassigning a car changed the truck");
        check(capture(car::displayDriverInfo).equals("Driver: Alex | License: TEST-2"), "New driver");
        try {
            truck.assignDriver(null);
            throw new AssertionError("Accepted a null driver");
        } catch (NullPointerException expected) {
            check(truck.getDriver() == shared, "Invalid assignment removed the driver");
        }
    }

    private static void testMain() {
        String[] entries = capture(() -> Main.main(new String[0])).split("\n\n");
        check(entries.length == 4, "Expected four vehicles");
        String[] types = {"Toyota car", "Ural motorcycle", "Volvo truck", "Nissan electric car"};
        String[] licenses = {"DEMO-101", "DEMO-102", "DEMO-102", "DEMO-101"};
        for (int i = 0; i < entries.length; i++) {
            String[] lines = entries[i].split("\n");
            check(lines[0].startsWith(types[i] + ": ") && lines[1].startsWith("Vehicle: ")
                    && lines[lines.length - 2].endsWith(licenses[i])
                    && lines[lines.length - 1].startsWith(types[i] + ": "),
                    "Unexpected loop output for " + types[i]);
        }
    }

    private static String capture(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream buffer = new PrintStream(bytes)) {
            System.setOut(buffer);
            action.run();
        } finally {
            System.setOut(original);
        }
        return bytes.toString().replace("\r\n", "\n").trim();
    }

    private static void check(boolean passed, String message) {
        if (!passed) {
            throw new AssertionError(message);
        }
    }
}
