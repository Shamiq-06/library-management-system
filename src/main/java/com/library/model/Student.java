package com.library.model;

public class Student extends User {
    private String studentNumber;
    private String major;

    public Student() {
        super();
    }

    public Student(String id, String name, String email, String studentNumber, String major) {
        super(id, name, email);
        this.studentNumber = studentNumber;
        this.major = major;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    @Override
    public String getUserType() {
        return "STUDENT";
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + getId() + '\'' +
                ", name='" + getName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", studentNumber='" + studentNumber + '\'' +
                ", major='" + major + '\'' +
                '}';
    }
}
