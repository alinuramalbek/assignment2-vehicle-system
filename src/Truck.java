public class Truck extends Vehicle {
    private final double capacity; // Payload in metric tonnes.
    private final int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " truck: diesel engine started.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Payload: " + capacity + " t | Axles: " + numAxles);
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " truck: diesel engine stopped.");
    }
}
