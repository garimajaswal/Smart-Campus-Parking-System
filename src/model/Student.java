
package model;

public class Student extends User {

    private String studentId;

    public Student(int userId, String name, String email,
                   String passwordHash, String studentId) {

        super(userId, name, email, passwordHash);
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void displayStudent() {
        displayUser();
        System.out.println("Student ID: " + studentId);
    }
}
