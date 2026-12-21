# Course Registration Management System

A Java-based application for organizing student details, course
information, and course registrations.


## Features

-   Manage student information.
-   Maintain course information.
-   Manage student course registrations.
-   Validate user input.
-   Separate application responsibilities into organized packages.

## Technologies Used

-   Java
-   JDK

## Sample Menu
========================================
     COURSE REGISTRATION SYSTEM
========================================

1. Add Student
2. View All Students
3. Search Student
4. Add Course
5. View Available Courses
6. Register Student for Course
7. View Student Registrations
8. Exit

========================================
Enter your choice:

## Project Structure

Course-Registration-Management-System/
├── Main/
│   └── Main.java
├── model/
│   ├── Course.java
│   ├── Registration.java
│   └── Student.java
├── Service/
│   ├── CourseManager.java
│   └── RegistrationManager.java
└── Util/
    └── InputValidator.java



### Compile and Run

If your Java files do not contain package declarations and `Main.java`
declares `public class Main`, you can compile and run from the project
root:

``` bash
mkdir out
javac -d out Main/Main.java model/*.java Service/*.java Util/*.java
java -cp out Main.Main
```

If your files contain `package` declarations, make sure the directory
structure matches those package names and adjust the compile/run
commands accordingly.


## Learning Outcomes

This project helped strengthen my practical understanding of Java and OOP by implementing a real-world Course Registration Management System

It also provided hands-on experience with:

-   Java classes and objects.
-   Object-oriented programming concepts.
-   Organizing code into packages and separate files.
-   Separating application logic from data models.
-   Input validation and basic application flow.


## Author

**Tanisha Kumari**



Github :https://github.com/tanisk23/Course-Registration-Management-System
