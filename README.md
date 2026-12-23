# Assignment 2: Vehicle Management System
Object-oriented Java project demonstrating abstraction, inheritance, method overriding, polymorphism, and association/aggregation (Vehicle → Car, Motorcycle, Truck, and Driver).

## Project Structure
- `src/Vehicle.java` — abstract base class with shared fields, driver association, and displayInfo()
- `src/Car.java`, `src/Motorcycle.java`, `src/Truck.java` — subclasses extending Vehicle
- `src/Driver.java` — driver entity with license details
- `src/Main.java` — runner demonstrating polymorphic iteration and unassigned vehicle handling
- `docs/screenshots/output1.png` — console output screenshot
## How to Run

1) Open the project in IntelliJ IDEA.
2) Run src/Main.java (Shift+F10).
## Output
![Program Output](docs/screenshots/output1.png)
## Reflection
Honestly, the most useful part of this assignment was finally seeing how OOP fits together in practice instead of just in slides. Wiring up Vehicle with Car, Motorcycle, and Truck felt natural once super and overriding methods clicked, and the Driver part reminded me not to forget edge cases like an unassigned vehicle (null). The trickiest part wasn't even the Java code—it was keeping the repo tidy and making sure the formatting and screenshots actually showed up properly.