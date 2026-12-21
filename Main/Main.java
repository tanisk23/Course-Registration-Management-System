package Main;
import java.util.Scanner;

import model.Student;
import model.Course;

import Service.CourseManager;
import Service.RegistrationManager;

import Util.InputValidator;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CourseManager courseManager = new CourseManager();

        RegistrationManager registrationManager =
                new RegistrationManager();

        boolean running = true;

        while (running) {

            System.out.println("\n================================");
            System.out.println(" COURSE REGISTRATION SYSTEM");
            System.out.println("================================");

            System.out.println("1. Admin Menu");
            System.out.println("2. Student Registration");
            System.out.println("3. Student Menu");
            System.out.println("4. View Available Courses");
            System.out.println("5. Exit");

            int choice = InputValidator.readInt(
                    sc, "Enter your choice: "
            );

            switch (choice) {

                case 1:

                    adminMenu(
                            sc,
                            courseManager,
                            registrationManager
                    );

                    break;

                case 2:

                    registerStudent(sc, registrationManager);

                    break;

                case 3:

                    studentMenu(
                            sc,
                            courseManager,
                            registrationManager
                    );

                    break;

                case 4:

                    courseManager.viewCourses();

                    break;

                case 5:

                    running = false;

                    System.out.println(
                            "Thank you for using Course Registration System!"
                    );

                    break;

                default:

                    System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }

    // Student Registration
    public static void registerStudent(
            Scanner sc,
            RegistrationManager registrationManager) {

        System.out.println("\n===== STUDENT REGISTRATION =====");

        int id = InputValidator.readInt(sc, "Enter Student ID: ");

        String name = InputValidator.readString(
                sc, "Enter Student Name: "
        );

        String email = InputValidator.readEmail(sc);

        Student student = new Student(id, name, email);

        registrationManager.addStudent(student);
    }

    // Admin Menu
    public static void adminMenu(
            Scanner sc,
            CourseManager courseManager,
            RegistrationManager registrationManager) {

        boolean adminRunning = true;

        while (adminRunning) {

            System.out.println("\n===== ADMIN MENU =====");

            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Update Course");
            System.out.println("4. Delete Course");
            System.out.println("5. View All Students");
            System.out.println("6. View All Registrations");
            System.out.println("7. Back to Main Menu");

            int choice = InputValidator.readInt(
                    sc, "Enter your choice: "
            );

            switch (choice) {

                case 1:

                    int id = InputValidator.readInt(
                            sc, "Enter Course ID: "
                    );

                    String name = InputValidator.readString(
                            sc, "Enter Course Name: "
                    );

                    int credits = InputValidator.readInt(
                            sc, "Enter Course Credits: "
                    );

                    int capacity = InputValidator.readInt(
                            sc, "Enter Course Capacity: "
                    );

                    if (id <= 0 || credits <= 0 || capacity <= 0) {
                        System.out.println(
                                "ID, credits and capacity must be positive!"
                        );
                        break;
                    }

                    Course course = new Course(
                            id, name, credits, capacity
                    );

                    courseManager.addCourse(course);

                    break;

                case 2:

                    courseManager.viewCourses();

                    break;

                case 3:

                    int updateId = InputValidator.readInt(
                            sc, "Enter Course ID to update: "
                    );

                    String newName = InputValidator.readString(
                            sc, "Enter New Course Name: "
                    );

                    int newCredits = InputValidator.readInt(
                            sc, "Enter New Credits: "
                    );

                    int newCapacity = InputValidator.readInt(
                            sc, "Enter New Capacity: "
                    );

                    if (newCredits <= 0 || newCapacity <= 0) {
                        System.out.println(
                                "Credits and capacity must be positive!"
                        );
                        break;
                    }

                    courseManager.updateCourse(
                            updateId,
                            newName,
                            newCredits,
                            newCapacity
                    );

                    break;

                case 4:

                    int deleteId = InputValidator.readInt(
                            sc, "Enter Course ID to delete: "
                    );

                    if (registrationManager.hasRegistrations(deleteId)) {

                        System.out.println(
                                "Cannot delete! Students are enrolled in this course."
                        );

                    } else {

                        courseManager.deleteCourse(deleteId);
                    }

                    break;

                case 5:

                    registrationManager.viewStudents();

                    break;

                case 6:

                    registrationManager.viewAllRegistrations();

                    break;

                case 7:

                    adminRunning = false;

                    break;

                default:

                    System.out.println("Invalid choice!");
            }
        }
    }

    // Student Menu
    public static void studentMenu(
            Scanner sc,
            CourseManager courseManager,
            RegistrationManager registrationManager) {

        int studentId = InputValidator.readInt(
                sc, "Enter your Student ID: "
        );

        Student student = registrationManager.getStudentById(studentId);

        if (student == null) {

            System.out.println("Student not found! Register first.");
            return;
        }

        boolean studentRunning = true;

        while (studentRunning) {

            System.out.println("\n===== STUDENT MENU =====");

            System.out.println("Welcome, " + student.getName());

            System.out.println("1. View Available Courses");
            System.out.println("2. Enroll in Course");
            System.out.println("3. Drop Course");
            System.out.println("4. View My Courses");
            System.out.println("5. View My Profile");
            System.out.println("6. Logout");

            int choice = InputValidator.readInt(
                    sc, "Enter your choice: "
            );

            switch (choice) {

                case 1:

                    courseManager.viewCourses();

                    break;

                case 2:

                    int courseId = InputValidator.readInt(
                            sc, "Enter Course ID to enroll: "
                    );

                    registrationManager.enrollCourse(
                            studentId,
                            courseId,
                            courseManager
                    );

                    break;

                case 3:

                    int dropId = InputValidator.readInt(
                            sc, "Enter Course ID to drop: "
                    );

                    registrationManager.dropCourse(
                            studentId,
                            dropId
                    );

                    break;

                case 4:

                    registrationManager.viewMyCourses(
                            studentId,
                            courseManager
                    );

                    break;

                case 5:

                    student.displayStudent();

                    break;

                case 6:

                    studentRunning = false;

                    System.out.println("Logged out successfully!");

                    break;

                default:

                    System.out.println("Invalid choice!");
            }
        }
    }
} 
    
