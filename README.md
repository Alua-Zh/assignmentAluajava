
# Object-Oriented Student Management System

## A. Project Overview

The Student Management System is a simple Java application designed to manage student information and course data.

The main purpose of this project is to store student details, update their GPA and credits, and perform basic calculations. The program also helps identify students with the highest GPA, count honors students, and calculate the total credits earned.

The project consists of three main classes: Student, Course, and Main.

This project demonstrates the basic principles of Object-Oriented Programming (OOP), including classes, objects, constructors, methods, encapsulation, getters, setters, arrays, loops, and conditional statements.

## B. Class Descriptions

### 1. Student Class

The Student class represents an individual student.

It contains five private fields:

- name — student's full name.
- id — student's identification number.
- major — student's academic program.
- gpa — student's current GPA.
- credits — total earned credits.

The constructor accepts the student's name, ID, and major. The GPA is initialized to 0.0, and credits are initialized to 0.

The class includes the following methods:

- Getters and setters — access and update private fields.
- addCredits(int c) — increases the student's credits.
- updateGPA(double newGPA) — updates the student's GPA.
- isHonors() — checks if the GPA is 3.5 or higher.
- toString() — returns student information as text.

### 2. Course Class

The Course class represents a university course.

It contains three private fields:

- courseName — name of the course.
- instructor — name of the instructor.
- students[] — an array of Student objects.

The constructor accepts the course name, instructor name, and array size.

The class includes the following methods:

- addStudent(Student s, int index) — adds a student to the array.
- courseAverageGPA() — calculates the average GPA of all students in the course.
- highestCreditStudent() — finds the student with the highest number of credits.
- toString() — displays course information.

The Course class demonstrates composition because it contains an array of Student objects and manages student information within a course.

### 3. Main Class

The Main class is the driver program that runs the application.

It creates five Student objects and stores them in a Student array.

The program updates their GPA and credits, displays their information, creates a Course object, and adds all students to the course.

It also contains three static methods:

- getTopStudent(Student[] arr) — finds the student with the highest GPA.
- countHonors(Student[] arr) — counts students with a GPA of 3.5 or higher.
- totalCredits(Student[] arr) — calculates the total credits earned by all students.

## C. Instructions to Compile and Run

To run this project, Java JDK and IntelliJ IDEA are required.

**Using IntelliJ IDEA:**

1. Open the project in IntelliJ IDEA.
2. Open the src folder.
3. Open Main.java.
4. Click the green Run button.
5. View the program output in the Run window.

**Using the Terminal:**

Navigate to the src directory and execute:

```bash
javac *.java
java Main
```

## D. Screenshots

The following screenshots demonstrate the program functionality:

1. Program Output — shows the Student Management System running successfully.
2. Student Information — displays student names, IDs, majors, GPA, and credits.
3. Course Information — demonstrates the course details and average GPA.
4. Array Processing — shows the highest GPA student, number of honors students, and total credits.

Screenshots are stored in the `docs/screenshots/` directory.

## E. Reflection

During this assignment, I learned how to create and use Java classes and objects. I practised working with constructors, private fields, getters, setters, arrays, loops, and methods. I also learned how to connect different classes and use arrays of objects to manage student information.

One of the challenges was implementing the calculations correctly and making sure that the program handled invalid data. I also learned why encapsulation is important in Object-Oriented Programming. Private fields protect data from direct access, while getters and setters allow controlled changes. Overall, this assignment helped me improve my Java programming skills and understand the basic principles of OOP.
