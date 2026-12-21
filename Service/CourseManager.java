package Service;

import java.util.ArrayList;
import model.Course;

public class CourseManager {

    private ArrayList<Course> courses = new ArrayList<>();

    // Add Course
    public boolean addCourse(Course course) {

        if (getCourseById(course.getCourseId()) != null) {
            System.out.println("Course ID already exists!");
            return false;
        }

        courses.add(course);

        System.out.println("Course added successfully!");
        return true;
    }

    // View All Courses
    public void viewCourses() {

        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        System.out.println("\n===== AVAILABLE COURSES =====");

        for (Course course : courses) {
            course.displayCourse();
        }
    }

    // Search Course
    public Course getCourseById(int courseId) {

        for (Course course : courses) {

            if (course.getCourseId() == courseId) {
                return course;
            }
        }

        return null;
    }

    // Update Course
    public boolean updateCourse(int courseId,
                                String name,
                                int credits,
                                int capacity) {

        Course course = getCourseById(courseId);

        if (course == null) {
            System.out.println("Course not found!");
            return false;
        }

        course.setCourseName(name);
        course.setCredits(credits);
        course.setCapacity(capacity);

        System.out.println("Course updated successfully!");
        return true;
    }

    // Delete Course
    public boolean deleteCourse(int courseId) {

        Course course = getCourseById(courseId);

        if (course == null) {
            System.out.println("Course not found!");
            return false;
        }

        courses.remove(course);

        System.out.println("Course deleted successfully!");
        return true;
    }

    // Check whether a course exists
    public boolean courseExists(int courseId) {
        return getCourseById(courseId) != null;
    }
}
