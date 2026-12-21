
package Service;

import java.util.ArrayList;
import java.util.HashMap;

import model.Student;
import model.Course;
import model.Registration;

public class RegistrationManager {

    private ArrayList<Student> students = new ArrayList<>();

    private HashMap<Integer, ArrayList<Registration>>
            registrations = new HashMap<>();

    private int registrationCounter = 1;

    // Register Student
    public boolean addStudent(Student student) {

        if (getStudentById(student.getStudentId()) != null) {
            System.out.println("Student ID already exists!");
            return false;
        }

        students.add(student);

        System.out.println("Student registered successfully!");
        return true;
    }

    // Search Student
    public Student getStudentById(int studentId) {

        for (Student student : students) {

            if (student.getStudentId() == studentId) {
                return student;
            }
        }

        return null;
    }

    // View All Students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        System.out.println("\n===== REGISTERED STUDENTS =====");

        for (Student student : students) {
            student.displayStudent();
            System.out.println("------------------------");
        }
    }

    // Enroll Student in Course
    public boolean enrollCourse(int studentId,
                                int courseId,
                                CourseManager courseManager) {

        Student student = getStudentById(studentId);

        if (student == null) {
            System.out.println("Student not found!");
            return false;
        }

        Course course = courseManager.getCourseById(courseId);

        if (course == null) {
            System.out.println("Course not found!");
            return false;
        }

        ArrayList<Registration> studentRegistrations =
                registrations.get(studentId);

        if (studentRegistrations == null) {
            studentRegistrations = new ArrayList<>();
        }

        // Check duplicate enrollment
        for (Registration registration : studentRegistrations) {

            if (registration.getCourseId() == courseId) {
                System.out.println("Already enrolled in this course!");
                return false;
            }
        }

        // Check course capacity
        int enrolledCount = 0;

        for (ArrayList<Registration> list : registrations.values()) {

            for (Registration registration : list) {

                if (registration.getCourseId() == courseId) {
                    enrolledCount++;
                }
            }
        }

        if (enrolledCount >= course.getCapacity()) {
            System.out.println("Course is full!");
            return false;
        }

        // Create registration
        Registration registration = new Registration(
                registrationCounter++,
                studentId,
                courseId
        );

        studentRegistrations.add(registration);

        registrations.put(studentId, studentRegistrations);

        System.out.println("Course enrollment successful!");

        return true;
    }

    // Drop Course
    public boolean dropCourse(int studentId, int courseId) {

        ArrayList<Registration> studentRegistrations =
                registrations.get(studentId);

        if (studentRegistrations == null) {
            System.out.println("No course registrations found!");
            return false;
        }

        for (Registration registration : studentRegistrations) {

            if (registration.getCourseId() == courseId) {

                studentRegistrations.remove(registration);

                if (studentRegistrations.isEmpty()) {
                    registrations.remove(studentId);
                }

                System.out.println("Course dropped successfully!");
                return true;
            }
        }

        System.out.println("You are not enrolled in this course!");
        return false;
    }

    // View Student Courses
    public void viewMyCourses(int studentId,
                              CourseManager courseManager) {

        Student student = getStudentById(studentId);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        ArrayList<Registration> studentRegistrations =
                registrations.get(studentId);

        if (studentRegistrations == null ||
            studentRegistrations.isEmpty()) {

            System.out.println("You have not enrolled in any courses.");
            return;
        }

        System.out.println("\n===== MY ENROLLED COURSES =====");

        for (Registration registration : studentRegistrations) {

            Course course = courseManager.getCourseById(
                    registration.getCourseId()
            );

            if (course != null) {
                course.displayCourse();
            }
        }
    }

    // View All Registrations (Admin)
    public void viewAllRegistrations() {

        if (registrations.isEmpty()) {
            System.out.println("No registrations available.");
            return;
        }

        System.out.println("\n===== ALL REGISTRATIONS =====");

        for (ArrayList<Registration> list : registrations.values()) {

            for (Registration registration : list) {

                registration.displayRegistration();

                System.out.println("------------------------");
            }
        }
    }

    // Check whether a course has registrations
    public boolean hasRegistrations(int courseId) {

        for (ArrayList<Registration> list : registrations.values()) {

            for (Registration registration : list) {

                if (registration.getCourseId() == courseId) {
                    return true;
                }
            }
        }

        return false;
    }
}
