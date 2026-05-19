package com.student.models;

/**
 * Represents a student in the system.
 * Stores all details related to a student.
 */
public class Student {

    private String studentId;
    private String name;
    private int age;
    private String email;
    private String phone;
    private String course;
    private String grade;
    private String photoPath;

    // Constructor
    public Student(String studentId, String name, int age,
                   String email, String phone,
                   String course, String grade,
                   String photoPath) {
        this.studentId = studentId;
        this.name      = name;
        this.age       = age;
        this.email     = email;
        this.phone     = phone;
        this.course    = course;
        this.grade     = grade;
        this.photoPath = photoPath;
    }

    // Getters
    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getCourse() {
        return course;
    }

    public String getGrade() {
        return grade;
    }

    public String getPhotoPath() {
        return photoPath;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
    }

    // Display student details
    public String toString() {
        return "------------------------------" +
                "\nStudent ID  : " + studentId +
                "\nName        : " + name +
                "\nAge         : " + age +
                "\nEmail       : " + email +
                "\nPhone       : " + phone +
                "\nCourse      : " + course +
                "\nGrade       : " + grade +
                "\n------------------------------";
    }
}