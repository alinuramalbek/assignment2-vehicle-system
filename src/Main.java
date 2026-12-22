public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "petrol");
        Motorcycle motorcycle = new Motorcycle("Ural", 2020, true);
        Truck truck = new Truck("Volvo", 2021, 12.5, 3);
        ElectricCar electricCar = new ElectricCar("Nissan", 2023, 5, 40);

        Driver dana = new Driver("Dana Ali", "DEMO-101");
        Driver arman = new Driver("Arman Bek", "DEMO-102");

        car.assignDriver(dana);
        motorcycle.assignDriver(arman);
        truck.assignDriver(arman);
        electricCar.assignDriver(dana);

        // The runtime type selects the engine and display methods for each entry.
        Vehicle[] vehicles = {car, motorcycle, truck, electricCar};
        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.displayDriverInfo();
            vehicle.stopEngine();
            System.out.println();
        }
    }
}
