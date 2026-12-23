# Assignment 2: Vehicle Management System

## A. Project Overview
This project is a Java-based Vehicle Management System designed to demonstrate core Object-Oriented Programming (OOP) principles: inheritance, abstraction, method overriding, composition, and aggregation.

- **Abstraction:** `Vehicle` is an abstract superclass defining shared attributes and abstract engine methods.
- **Inheritance:** `Car`, `Motorcycle`, and `Truck` extend `Vehicle` and reuse its fields and constructor using `super`.
- **Composition & Aggregation:** Each `Vehicle` holds a reference to a `Driver` object, and one `Driver` can be assigned to multiple `Vehicle` objects.

## B. Class Hierarchy
- **`Vehicle` (Abstract Superclass):** Contains `protected` fields (`brand`, `year`, `driver`), a constructor, abstract methods (`startEngine()`, `stopEngine()`), and concrete methods (`displayInfo()`, `displayDriver()`, `setDriver()`).
- **`Car` (Subclass):** Adds `private` fields `doors` and `fuelType`.
- **`Motorcycle` (Subclass):** Adds `private` field `hasSidecar`.
- **`Truck` (Subclass):** Adds `private` fields `capacity` and `numAxles`.
- **`Driver`:** Contains `private` fields `name` and `licenseNumber` and the `displayDriverInfo()` method.

### Overridden Methods
- `startEngine()` and `stopEngine()` are implemented in each subclass to print behavior specific to that vehicle type.
- `displayInfo()` is overridden in each subclass using `super.displayInfo()` to print both common and specific details.

### Access Modifiers
- `protected` is used in `Vehicle` so subclasses can directly access `brand`, `year`, and `driver`.
- `private` is used in subclasses and `Driver` for encapsulation.
- `public` is used for constructors and methods accessed from `Main`.

## C. Instructions to Compile and Run
Navigate to the `src` folder and run:
```bash
javac *.java
java Main
```

## D. Screenshots
![Program Output](docs/screenshots/output.png)

## E. Reflection
Using inheritance simplified the design because common fields like `brand` and `year` and shared driver methods only had to be written once in `Vehicle` instead of repeating them in `Car`, `Motorcycle`, and `Truck`. Storing all three vehicle types in a single `Vehicle[]` array also made processing them in one loop very clean.

Method overriding allowed each subclass to customize `startEngine()`, `stopEngine()`, and `displayInfo()` for its own type while keeping a consistent interface. Working with `protected` and `private` modifiers required careful planning to decide which fields subclasses needed directly versus which fields should stay encapsulated inside each class.