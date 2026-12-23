# Assignment 2: Vehicle Management System

This is the first part of the assignment. The project is still in progress
and currently shows basic work with classes, objects, constructors, and
methods in Java.

## Project Overview

The program creates a car and a motorcycle. Each object stores its own data
and prints it to the console. For now, the two classes are separate.

## Current Classes

- `Car` has fields `brand`, `year`, `doors`, `fuelType` and method `displayInfo()`
- `Motorcycle` has fields `brand`, `year`, `hasSidecar` and method `displayInfo()`
- `Main` creates one car and one motorcycle using `new` and calls `displayInfo()` for both

## Project Files

All source files are located in the `src` folder:

- `Car.java`
- `Motorcycle.java`
- `Main.java`

## How to Run

Open `src/Main.java` in IntelliJ IDEA and run the `main` method.

## Current Program Output

When running the program, the console shows:

- Car: Toyota, year: 2022, doors: 4, fuel: Petrol
- Motorcycle: Honda, year: 2021, has sidecar: false

## Remaining Work

These parts are not finished yet:

- add the `Truck` class
- create a parent class for all vehicles
- add start and stop engine methods
- add drivers and link them to vehicles
- process all vehicles in a loop
- complete the final report

## Reflection

In this part, I practiced grouping data inside separate classes and setting
initial values with constructors. The `displayInfo()` method makes it easy
to print object details. In the next part, I will connect the classes using
inheritance and add drivers.
