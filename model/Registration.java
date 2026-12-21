package model;

public class Registration {
    private int registrationId;
    private int studentId;
    private int courseId;

    public Registration(int registrationId,
                        int studentId, int courseId) {

        this.registrationId = registrationId;
        this.studentId = studentId;
        this.courseId = courseId;
    }

    public int getRegistrationId() {
        return registrationId;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void displayRegistration() {
        System.out.println("Registration ID: " + registrationId);
        System.out.println("Student ID: " + studentId);
        System.out.println("Course ID: " + courseId);
    }

}
