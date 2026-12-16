# Assignment 1: Object-Oriented Student Management System

A small Java console program that models students and the courses they take. It shows the core ideas of object-oriented programming: classes, objects, constructors, encapsulation, arrays of objects, and composition between classes.

---

## A. Project Overview

### Purpose

The program keeps track of students (name, ID, major, GPA and earned credits) and puts them into a course. From that data it can answer simple questions: who has the highest GPA, who has the most credits, how many students are on the honors list, what the course's average GPA is, and how many credits the group has earned in total.

### Classes

| Class | Role |
|-------|------|
| `Student` | One student and their academic record. All data is private and changed only through validated methods. |
| `Course` | A course with an instructor and a fixed-size array of `Student` objects. Calculates the average GPA and finds the student with the most credits. |
| `Main` | The driver program. Creates students, updates them, enrolls them in a course, shows the error handling and runs the array-processing tasks from Part 2. |

### How the project uses the topics from the course

| Topic | Where it appears |
|-------|------------------|
| Data types and variables | `String`, `double` and `int` fields in `Student`; `double[]` and `int[]` update data in `Main` |
| Conditions | Validation in setters, `isHonors()`, the max searches in `highestCreditStudent()` and `getTopStudent()` |
| Loops | `for` and for-each loops for averages, counts, totals and max searches |
| Arrays | `Student[]` inside `Course`; `Student[]` of six students in `Main` |
| Classes, objects, constructors | `Student(name, id, major)`, `Course(courseName, instructor, size)` |
| Encapsulation and data hiding | Every field is `private`; other classes read and change data only through getters, setters and methods |
| Abstraction | `Main` calls `course.courseAverageGPA()` without knowing how the array is stored or how empty seats are skipped |
| Composition | A `Course` owns a `Student[]` array and works with the students it holds |
| Error handling | Invalid GPA, negative credits, empty names, bad array indexes and taken seats all throw clear exceptions |

---

## B. Class Descriptions

### UML class diagram

```mermaid
classDiagram
    class Student {
        -String name
        -String id
        -String major
        -double gpa
        -int credits
        +Student(String name, String id, String major)
        +getName() String
        +getId() String
        +getMajor() String
        +getGpa() double
        +getCredits() int
        +setName(String name)
        +setId(String id)
        +setMajor(String major)
        +setGpa(double gpa)
        +setCredits(int credits)
        +addCredits(int c)
        +updateGPA(double newGPA)
        +isHonors() boolean
        +toString() String
    }
    class Course {
        -String courseName
        -String instructor
        -Student[] students
        +Course(String courseName, String instructor, int size)
        +getCourseName() String
        +getInstructor() String
        +getCapacity() int
        +getEnrolledCount() int
        +addStudent(Student s, int index)
        +courseAverageGPA() double
        +highestCreditStudent() Student
        +toString() String
    }
    class Main {
        +main(String[] args)$
        +getTopStudent(Student[] arr)$ Student
        +countHonors(Student[] arr)$ int
        +totalCredits(Student[] arr)$ int
    }
    Course o-- "0..size" Student : students[]
    Main ..> Course : uses
    Main ..> Student : uses
```

### `Student`

**Fields** (all `private`):

| Field | Type | Meaning |
|-------|------|---------|
| `name` | `String` | Full name |
| `id` | `String` | Student ID, for example `S1001` |
| `major` | `String` | Academic program |
| `gpa` | `double` | Current GPA on a 0.0 to 4.0 scale |
| `credits` | `int` | Total earned credits |

**Constructor:** `Student(String name, String id, String major)` sets the three given values through their setters, so they are validated too, and starts every student with `gpa = 0.0` and `credits = 0`.

**Methods:**

| Method | What it does |
|--------|--------------|
| `getName()`, `getId()`, `getMajor()`, `getGpa()`, `getCredits()` | Return the field values |
| `setName()`, `setId()`, `setMajor()` | Change the text fields; reject `null` or empty text |
| `setGpa(double)` | Changes the GPA; rejects values outside 0.0 to 4.0 |
| `setCredits(int)` | Changes the credits; rejects negative numbers |
| `addCredits(int c)` | Adds newly earned credits; `c` must be positive |
| `updateGPA(double newGPA)` | Sets a new GPA (uses `setGpa`, so the same range check applies) |
| `isHonors()` | Returns `true` when the GPA is at least 3.5 |
| `toString()` | Returns one line with every field and the honors status |

Invalid data throws an `IllegalArgumentException` with a message that says what was wrong, so an object can never end up in an invalid state.

### `Course`

**Fields** (all `private`): `courseName`, `instructor` and `students`, a `Student[]` array whose size is fixed when the course is created.

**Constructor:** `Course(String courseName, String instructor, int size)` checks that the names are not empty and that the size is positive, then creates an empty array with `size` seats.

**Methods:**

| Method | What it does |
|--------|--------------|
| `addStudent(Student s, int index)` | Puts a student into seat `index`. Throws `IndexOutOfBoundsException` for an index outside the array, `IllegalStateException` if the seat is already taken, and `IllegalArgumentException` for a `null` student |
| `courseAverageGPA()` | Averages the GPA of enrolled students; empty seats are skipped; returns 0.0 for an empty course |
| `highestCreditStudent()` | Returns the student with the most credits, or `null` if nobody is enrolled |
| `getEnrolledCount()` | Counts filled seats |
| `getCourseName()`, `getInstructor()`, `getCapacity()` | Read-only access to course details |
| `toString()` | Summary line (name, instructor, enrolled/capacity, average GPA) followed by every seat |

**Composition relationship:** a `Course` *has* students. It stores them in its own private `Student[]` array, and outside code cannot reach that array directly. Students are added only through `addStudent`, which checks every insertion. The course's calculations work by asking each `Student` for its data through getters, so `Course` never touches `Student`'s private fields. This is composition in the general OOP sense of a "has-a" relationship: a `Course` is built from `Student` objects. In strict UML terms it is drawn as aggregation (hollow diamond), because the same `Student` objects also exist outside the course in `Main`'s array and are not destroyed with it.

### `Main`

The driver program:

1. Creates six `Student` objects in a `Student[]` array and prints one to show the starting values.
2. Updates every student's GPA and credits in a loop, gives one student extra credits and changes another student's major, then prints them all with `toString()`.
3. Tries invalid updates (GPA 4.7, negative credits, empty name) and prints the error messages.
4. Creates a `Course` with 6 seats, enrolls five students, and shows that a bad index and a taken seat are rejected.
5. Prints the course summary, the highest-credit student and the average GPA.
6. Part 2: runs the three static methods on the student array.

**Static array-processing methods (Part 2):**

| Method | Result |
|--------|--------|
| `Student getTopStudent(Student[] arr)` | Student with the highest GPA |
| `int countHonors(Student[] arr)` | Number of students with GPA at least 3.5 |
| `int totalCredits(Student[] arr)` | Sum of every student's credits |

All three skip `null` entries, so they also work on partly filled arrays.

---

## C. Instructions to Compile and Run

You need JDK 8 or newer (tested with JDK 25).

```bash
cd src
javac *.java
java Main
```

To keep the compiled `.class` files out of the source folder, from the project root:

```bash
javac -d out src/*.java
java -cp out Main
```

---

## D. Screenshots

**Part 1: creating and updating students, and error handling**

![Students created, updated and invalid data rejected](docs/screenshots/01-students.png)

**Course enrollment, highest-credit student and average GPA**

![Course enrollment and calculations](docs/screenshots/02-course.png)

**Part 2: student array processing**

![Top GPA student, honors count and total credits](docs/screenshots/03-array-processing.png)

**Full program run (real terminal capture)**

![Full program output](docs/screenshots/04-full-run.png)

**Checking the results by hand:**

- Course average GPA = (3.80 + 3.20 + 3.95 + 2.75 + 3.50) / 5 = 17.20 / 5 = **3.44**
- Highest-credit student in the course = Madina Nurlanova with **90** credits
- Top GPA in the array = Madina Nurlanova with **3.95**
- Honors students = Aruzhan (3.80), Madina (3.95), Aigerim (3.50) = **3**. A GPA of exactly 3.5 counts.
- Total credits = 60 + 45 + 90 + 45 + 75 + 52 = **367**

---

## E. Reflection

In this assignment I learned how to build a program from small classes that work together. The most useful idea for me was encapsulation. At first, getters and setters looked like extra work, but then I saw why they matter: because every change goes through a setter, the program can check the data in one place. For example, a GPA can never be above 4.0 and credits can never be negative. I also learned how a Course can hold an array of Student objects, and how to use loops to find the average GPA, the student with the most credits, and the top student.

The hardest part was handling empty seats in the course array. If a seat is empty, the program crashes when it tries to use it, so every loop has to skip empty seats, and the average must not divide by zero. I also had to decide what to do when someone uses a wrong index or a seat that is already taken. I chose to show a clear error message instead of failing quietly. In the end I think OOP makes a program easier to understand: each class takes care of its own data, the rules are written next to that data, and if I change something inside one class, the rest of the program still works.

---

## Repository Structure

```
assignment1-student-management/
├── src/
│   ├── Student.java
│   ├── Course.java
│   └── Main.java
├── docs/
│   └── screenshots/
│       ├── 01-students.png
│       ├── 02-course.png
│       └── 03-array-processing.png
├── README.md
└── .gitignore
```

The UML class diagram is in section B above and is rendered by GitHub from Mermaid.
