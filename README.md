# Vehicle Management System

**Assignment 2 · Object-Oriented Programming in Java**

## Project overview

This console program assigns two drivers to four vehicles. [Main.java](src/Main.java) stores the fleet in a single `Vehicle[]` array. For each entry, the loop starts the engine, prints the vehicle and driver details, then stops the engine. The messages simulate these actions.

The Toyota and the Nissan share a driver, but their startup messages differ. Java chooses the method implementation from the actual object in the array. This is an example of runtime polymorphism.

## Compile and run

Use a Java Development Kit (JDK) with `javac` and `java` on your path. The project was tested with JDK 27 and uses only the Java standard library. Run these commands from the repository root.

```sh
javac -d out src/*.java
java -cp out Main
```

The compiler writes class files to `out/`. Git ignores this directory.

## Class hierarchy

[Vehicle](src/Vehicle.java) is an abstract superclass. Its constructor initializes the brand and year. Its concrete `displayInfo()` method prints both values. The abstract methods `startEngine()` and `stopEngine()` require each concrete vehicle type to define its own behavior.

| Class | Direct superclass | Additional data | Engine behavior |
| --- | --- | --- | --- |
| [Car](src/Car.java) | Vehicle | Door count and fuel type | Prints the fuel type at startup and reports shutdown |
| [Motorcycle](src/Motorcycle.java) | Vehicle | Presence of a sidecar | Reports motorcycle startup and shutdown |
| [Truck](src/Truck.java) | Vehicle | Payload in metric tonnes and axle count | Reports diesel engine startup and shutdown |
| [ElectricCar](src/ElectricCar.java) | Car | Battery capacity in kWh | Reports when the electric motor is ready or off |

Each direct subclass of `Vehicle` calls `super(brand, year)`. The `ElectricCar` constructor calls the `Car` constructor with the fuel type set to `"electric"`. This makes `ElectricCar` an indirect subclass of `Vehicle`.

Each override of `displayInfo()` calls `super.displayInfo()` before adding its own details. For the Nissan, the three levels print the brand and year, then the doors and fuel type, then the battery capacity.

![UML diagram showing the Vehicle hierarchy, vehicle-owned assignments and shared drivers](docs/uml-diagram.png)

### Driver relationships

- **Composition.** Every vehicle creates and owns one private `DriverAssignment`. Reassigning a vehicle changes only its own record.
- **Aggregation.** [Driver](src/Driver.java) objects exist independently. Two assignments can refer to the same driver. For example, the Ural and the Volvo both reference Arman Bek. The driver's `displayDriverInfo()` method prints the name and license number.
- **Null handling.** Until a driver is assigned, the vehicle prints `Driver: unassigned`. Passing `null` to `assignDriver` raises a `NullPointerException` before the current assignment changes. Constructors also reject null text fields.

### Access modifiers

| Visibility | Use in the project |
| --- | --- |
| `public` | The main loop calls the engine and display methods through the `Vehicle` interface provided by the abstract class. |
| `protected` | Subclasses call the superclass constructor and read the immutable `brand` field in their engine messages. |
| `private` | The year, vehicle-specific fields, driver details and assignment record stay inside their declaring classes. |
| Package-private (no modifier) | The tests use `getDriver()` to check object identity. The method is available within the same package. |

## Program output

The license number `DEMO-101` appears under both the Toyota and the Nissan. The Ural and Volvo share `DEMO-102`. The names and license numbers are fictional.

<img src="docs/screenshots/fleet.png" width="560" alt="Console run showing four vehicle types, their specifications, drivers and engine messages">

## Tests

Run the following commands from the repository root.

```sh
javac -d out src/*.java tests/VehicleTest.java
java -cp out VehicleTest
```

[VehicleTest.java](tests/VehicleTest.java) checks each subclass independently. It compares the engine messages and specifications with the expected output, including the brand and year passed through the constructor chain. It also checks shared driver identity, reassignment, an unassigned vehicle and rejection of a null driver. The final test runs `Main` and checks all four output blocks in array order.

<img src="docs/screenshots/tests.png" width="560" alt="Console run reporting that all vehicle tests passed">

## Reflection

Adding the electric car showed where inheritance saved the most work. The existing car code already printed the door count and fuel type, so the new class only had to add the battery line to the display. Overriding the two engine methods also let the Nissan report that its motor was ready while the Toyota reported a petrol engine start. The loop could handle both with the same method calls.

The tricky part was choosing between protected and default access. Both work for classes in the same package, so a successful compilation alone could hide the difference. I used `protected` for the brand because subclasses need it in their messages, even if a subclass later moves to another package. I left `getDriver()` package-private because the tests need to compare references and the main loop only needs to display the driver.
