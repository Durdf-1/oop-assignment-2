# Assignment 2: Vehicle Management System

## Project Overview

This Java program manages cars, motorcycles, and trucks using one abstract
parent class, `Vehicle`, and three subclasses for the specific vehicle
types. Each vehicle owns an `Engine` object, can start and stop its engine,
and can display its assigned driver.

The project demonstrates core OOP concepts: inheritance, abstraction,
method overriding, composition, aggregation, and polymorphism using an
array of `Vehicle` objects processed in a loop.

## Class Hierarchy

`Vehicle` is the abstract superclass. `Car`, `Motorcycle`, and `Truck`
extend `Vehicle` and inherit its shared fields and methods. Each subclass
adds its own attributes and engine behavior.

The subclass constructors use `super(brand, year)` to initialize the fields
from `Vehicle`. The `startEngine()` and `stopEngine()` methods are declared
abstract in `Vehicle` and overridden in each subclass. All subclasses also
override `displayInfo()` and call `super.displayInfo()` to reuse the shared
output logic.

`brand`, vehicle-specific attributes, and driver details are private to
protect the data. The `year` field is protected so subclasses can access it.
Public methods provide the main interface for each class.

Each `Vehicle` creates and owns its own `Engine` object. This represents
composition. `Main` creates `Driver` objects separately and assigns them to
vehicles. One driver can be assigned to several vehicles and exists on their
own. This represents aggregation.

The engine helper methods have no access modifier, so they have default
(package-private) access. Subclasses can call them because all classes are
in the same package.

## Class Diagram

![UML class diagram](docs/uml-diagram.png)

```mermaid
classDiagram
    Vehicle <|-- Car
    Vehicle <|-- Motorcycle
    Vehicle <|-- Truck
    Vehicle *-- Engine : owns
    Vehicle o-- Driver : assigned driver

    class Vehicle {
        <<abstract>>
        -String brand
        #int year
        -Engine engine
        -Driver driver
        +startEngine() void
        +stopEngine() void
        +displayInfo() void
        +setDriver(Driver) void
        +displayDriverInfo() void
    }

    class Engine {
        -boolean running
        +start() void
        +stop() void
    }

    class Car {
        -int doors
        -String fuelType
        +startEngine() void
        +stopEngine() void
        +displayInfo() void
    }

    class Motorcycle {
        -boolean hasSidecar
        +startEngine() void
        +stopEngine() void
        +displayInfo() void
    }

    class Truck {
        -double capacity
        -int numAxles
        +startEngine() void
        +stopEngine() void
        +displayInfo() void
    }

    class Driver {
        -String name
        -String licenseNumber
        +displayDriverInfo() void
    }
```

## Project Files

The repository contains these files:

- `src/Vehicle.java` - abstract parent class
- `src/Engine.java` - engine class used by each vehicle
- `src/Car.java` - car subclass
- `src/Motorcycle.java` - motorcycle subclass
- `src/Truck.java` - truck subclass
- `src/Driver.java` - driver class
- `src/Main.java` - creates objects, assigns drivers, and runs the loop
- `docs/screenshots/output.png` - console output image
- `docs/uml-diagram.png` - UML class diagram image

## Instructions to Compile and Run

### Option 1: Using IntelliJ IDEA

Open the project in IntelliJ IDEA, navigate to `src/Main.java`, and run the
`main` method.

### Option 2: Using Terminal

From the `src` folder, compile and run the program:

```text
javac *.java
java Main
```

## Program Output and Screenshots

When running the program, the console prints the vehicle actions, details,
and driver information:

```text
Car engine started.
Brand: Toyota, year: 2022
Type: Car, doors: 4, fuel: Petrol
Car engine stopped.
Driver: Arman Nurlanov, license: KZ-102938

Motorcycle engine started.
Brand: Honda, year: 2021
Type: Motorcycle, has sidecar: false
Motorcycle engine stopped.
Driver: Dana Sarsen, license: KZ-564731

Truck engine started.
Brand: Volvo, year: 2020
Type: Truck, capacity: 18.5 tons, axles: 3
Truck engine stopped.
Driver: Arman Nurlanov, license: KZ-102938
```

![Console output](docs/screenshots/output.png)

## Testing

To verify that the program works correctly, I tested these cases:

- creating `Car`, `Motorcycle`, and `Truck` objects with constructor chaining through `super`
- starting and stopping each vehicle's engine
- checking the overridden `displayInfo()` output for all subclasses
- assigning the same `Driver` object to the car and the truck
- handling a vehicle with no assigned driver without a null error
- storing all vehicles in a `Vehicle` array and processing them in a loop

## Git Workflow

The repository uses these branches:

- `main` - final working release
- `feature/vehicle` - abstract superclass, subclasses, and engine class
- `feature/driver` - driver class, composition, and aggregation logic
- `feature/main` - main program and vehicle array loop
- `feature/docs` - README report, screenshots, and UML diagram

## Reflection

Using an abstract parent class made the design simpler. Shared fields and
methods are in one place instead of being repeated in `Car`, `Motorcycle`,
and `Truck`. Method overriding lets each vehicle print its own engine
messages and details. The `Vehicle` array lets one loop process all types.

One challenge was choosing access modifiers. The engine helper methods use
default (package-private) access, so all related classes must stay in the
same package. The protected `year` field is available to subclasses without
being public. The null check in `displayDriverInfo()` prevents an error when
a vehicle has no driver.
