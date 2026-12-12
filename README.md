# Assignment 1 - Petri Lab

## 1. About the project

This program simulates a colony of microbes in a Petri dish. Microbes can eat, lose energy, divide and die. The dish stores microbes in an array and runs the simulation for 8 ticks. PetriTests checks if the methods work correctly.

## 2. How to run

Java 17 or newer is required. I used Java 21 and IntelliJ IDEA.

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Results

All 17 tests passed with 0 failed. At the end of the simulation there were 6 living microbes. Tiny was the strongest with 54 energy, and the average energy was 30.0.

### Main simulation

![Simulation](docs/screenshots/main_simulation.png)

![Ticks](docs/screenshots/main_ticks.png)

![Final results](docs/screenshots/main_output.png)

### Tests

![Tests](docs/screenshots/tests_output.png)

### Class diagram

![UML](docs/classes.png)

## 4. Questions

**Why are there no setters for species, energy and generation?**

Species should not change after creation. Energy changes through eat, live and divide, so it stays in the correct range. Generation is set when a new microbe is created or produced by division.

**Why does tick() save before?**

Count can increase when new microbes are added. Before keeps the original count, so only microbes that were in the dish at the start of the tick are processed. Even if new microbes cannot divide yet, they should not be processed until the next tick.

**One bug and how I fixed it**

I had a duplicate Microbe class because I put its code in PetriTests.java too. I fixed it by keeping each class in its own file.

## 5. AI use

I used ChatGPT to understand Java, explain methods, help with implementation and fix errors in all four classes. I also used it for the UML diagram and README. I tested the program in IntelliJ IDEA.
