// Inherits the door and fuel information from Car and uses an electric motor.
public class ElectricCar extends Car {
    private final int batteryKWh;

    public ElectricCar(String brand, int year, int doors, int batteryKWh) {
        super(brand, year, doors, "electric");
        this.batteryKWh = batteryKWh;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " electric car: motor ready.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Battery: " + batteryKWh + " kWh");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " electric car: motor off.");
    }
}
