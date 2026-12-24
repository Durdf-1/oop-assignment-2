# Assignment 2: Vehicle Management System

## Project Overview

This Java program manages cars, motorcycles, and trucks. It uses one general
`Vehicle` class and three classes for the vehicle types. Each vehicle has
an `Engine` object, can start and stop its engine, and can display its driver.

The project uses inheritance, abstract methods, method overriding, an array
of objects, and a loop. A `Driver` object can be assigned to more than one
vehicle.

## Class Hierarchy

`Vehicle` is the abstract parent class. `Car`, `Motorcycle`, and `Truck`
extend it. Each child class has its own fields and engine messages.

The child constructors call `super(brand, year)` to set the fields from
`Vehicle`. The `startEngine()` and `stopEngine()` methods are abstract in
`Vehicle`. Each child class overrides them. The child classes also override
`displayInfo()` and call `super.displayInfo()` to print the shared details.

`brand`, vehicle details, and driver details are private. The `year` field
is protected, as requested in the assignment. Public methods provide access
to the behavior of each class.

### Class Diagram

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

Each `Vehicle` creates and owns an `Engine` object. This is composition.
`Main` creates the `Driver` objects separately and assigns them to vehicles.
The same driver can be assigned to more than one vehicle. This is aggregation
because a driver can exist and be used on their own.

The engine helper methods have no access modifier. This is default
(package-private) access. Subclasses can call them because all the classes
are in the same package.

## Project Files

All source files are in the `src` folder:

- `Vehicle.java` contains the abstract parent class
- `Engine.java` contains the engine used by each vehicle
- `Car.java` contains the car class
- `Motorcycle.java` contains the motorcycle class
- `Truck.java` contains the truck class
- `Driver.java` contains the driver class
- `Main.java` creates the objects and runs the program

## How to Run

Open the project in IntelliJ IDEA. Open `src/Main.java` and run the `main`
method.

## Current Program Output

The program displays the vehicle and driver details:

```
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

## Testing

- The program creates a `Car`, a `Motorcycle`, and a `Truck`
- Each vehicle starts and stops its engine
- Each vehicle displays its own details
- The same driver is assigned to the car and truck
- Each vehicle has its own engine object
- A vehicle without a driver displays `Driver: not assigned`
- The `Vehicle[]` array stores different vehicle types and the loop processes each one

## Git Workflow

The repository uses these branches:

- `main` contains the finished project
- `feature/vehicle` contains the vehicle classes
- `feature/driver` contains the driver relationship
- `feature/main` contains the program that creates and processes vehicles
- `feature/docs` contains the report and diagram

## Reflection

Inheritance keeps the shared vehicle fields and methods in one class. This
avoids repeating them in `Car`, `Motorcycle`, and `Truck`. Method overriding
lets each type show its own details and engine messages. The `Vehicle[]`
array can store all three types, so one loop can process them.

The `private` fields keep data inside their classes. The `protected` `year`
field can be used by child classes. The engine helper methods use default
access because only classes in this package need them. A vehicle's driver
can be `null` before one is assigned, so `displayDriverInfo()` checks it.
