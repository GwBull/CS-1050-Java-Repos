# CS 1050 – Java Programming ☕

My coursework from **CS 1050** at **MSU Denver** (Fall 2026, Professor Harding). It covers Java from a first "Hello" program up to classes, inheritance and file input/output.

**Student:** George Bull
**Tools:** Java · Eclipse · Git & GitHub Desktop

---

## 📚 What I learned

| Module | Topics |
|--------|--------|
| **GEMO1** | Java basics, variables, output, arithmetic |
| **GEMO2** | User input with `Scanner`, `if/else` decisions, string concatenation |
| **GEMO3** | Writing methods, parameters and return values, loops, pass-by-value |
| **GEMO4** | Arrays, passing and returning arrays, averages and comparisons |
| **GEMO5** | Classes and objects, constructors, static members, inheritance, reading files |

---

## 🗂️ Programs

### Module 1: Getting started
- **`Hello.java`**: my first Java program.
- **`GEMO1GradeCalculation.java`**: calculates a final class grade from weighted categories.

### Module 2: Input and decisions
- **`GradeCalc.java`**: asks for each category grade and works out a weighted final grade.
- **`ConcertTickets.java`**: prices a concert ticket based on the section (F, C, S, U) and row number, with input validation.
- **`madlib.java`**: builds a Mad Libs story from words the user types in.

### Module 3: Methods
- **`M03L12Lab1SumMethod.java`**: a method that adds up every number from 1 to a max.
- **`M03L12Lab2PowerMethod.java`**: calculates powers (base^exponent) with a loop inside a method.
- **`M03SwapMethod.java`**: shows how Java passes primitives by value, using a swap method.
- **`AnimalLabMethods.java`** / **`L13Methodstesting.java`**: methods for animal weight categories and weekly food.

### Module 4: Arrays
- **`MO4L15IntrotoArrays.java`**: stores student names and grades in arrays and finds the average.
- **`MO4L16PassAndReturnArrays.java`**: splits the same program into methods that pass arrays around.
- **`M04PassArraysLab.java`**: shows array references compared with real copies.
- **`ProjectIteration1AnimalRescue.java`**: **Project, Iteration 1.** An animal rescue program that tracks pets, weights and daily food, then finds the weekly totals and which pets eat above or below average.

### Module 5: Classes and objects
- **`GEMO5CarDealerShipLab.java`**: `Car` and `Dealership` classes with a lot-size limit, a full inventory list and the most expensive car.
- **`DealershipFileTest.java`** + `cars1.txt` / `cars2.txt`: reads car data in from text files.
- **`GEMO5SimpleRectangleClass.java`**: a rectangle class that works out area and perimeter.
- **`TestSimpleCircle.java`** / **`TestCircleObjectClassIntro.java`**: circle objects, constructors and static counters.
- **`TestShapesInheritance.java`**: a `Circle` class that inherits from a `GeometricShape` class.
- **`UnitTestProject1AnimalDesign.java`**: unit tests for the animal rescue project's calculations.

> 🐾 The finished **Animal Rescue Project (Iteration 2)**, which uses `Animal` and `RescueCenter` classes and reads from and writes to files, is in its own repo.

---

## 📁 Repo layout

```
CS 1050 Java Repos/
├── Eclipse Workspace/
│   ├── GEMO1/   # Java basics
│   ├── GEMO2/   # Input and decisions
│   ├── GEMO3/   # Methods
│   ├── GEMO4/   # Arrays + Project Iteration 1
│   └── GEMO5/   # Classes, inheritance, files
└── Tech Docs/   # Setup guides and my developer tech doc
```

## ▶️ Running a program

Open the `Eclipse Workspace` folder in Eclipse and run any `.java` file. Or from Terminal:

```bash
cd "Eclipse Workspace/GEMO2"
javac ConcertTickets.java
java ConcertTickets
```
