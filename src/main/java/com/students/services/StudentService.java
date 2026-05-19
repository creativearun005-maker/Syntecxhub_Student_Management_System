package com.student.services;

import com.student.exceptions.InvalidInputException;
import com.student.exceptions.StudentAlreadyExistsException;
import com.student.exceptions.StudentNotFoundException;
import com.student.interfaces.StudentOperations;
import com.student.models.Student;
import java.util.ArrayList;

/**
 * Handles all student related operations.
 * Implements StudentOperations interface.
 * Uses ArrayList to store all students in memory.
 */
public class StudentService implements StudentOperations {

    // ArrayList to store all students in the system
    private ArrayList<Student> students;

    // counter to generate unique student IDs
    private int studentCounter;

    // Constructor
    public StudentService() {
        this.students       = new ArrayList<>();
        this.studentCounter = 1;
    }

    /**
     * Adds a new student to the system.
     * Validates all input before adding.
     */
    @Override
    public void addStudent(String name, int age, String email,
                           String phone, String course, String grade,
                           String photoPath)
            throws StudentAlreadyExistsException, InvalidInputException {

        // check if name is valid
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException(
                    "Student name cannot be empty."
            );
        }

        // check if age is valid
        if (age <= 0 || age > 100) {
            throw new InvalidInputException(
                    "Student age must be between 1 and 100."
            );
        }

        // check if email is valid
        if (email == null || email.trim().isEmpty()) {
            throw new InvalidInputException(
                    "Student email cannot be empty."
            );
        }

        // check if phone is valid
        if (phone == null || phone.trim().isEmpty()) {
            throw new InvalidInputException(
                    "Student phone cannot be empty."
            );
        }

        // check if course is valid
        if (course == null || course.trim().isEmpty()) {
            throw new InvalidInputException(
                    "Student course cannot be empty."
            );
        }

        // check if grade is valid
        if (grade == null || grade.trim().isEmpty()) {
            throw new InvalidInputException(
                    "Student grade cannot be empty."
            );
        }

        // check if student with same email already exists
        for (Student student : students) {
            if (student.getEmail().equalsIgnoreCase(email.trim())) {
                throw new StudentAlreadyExistsException(
                        "Student with email " + email +
                                " already exists in the system."
                );
            }
        }

        // generate unique student ID
        String studentId = "STU-" + String.format("%03d", studentCounter++);

        // create new student and add to list
        Student newStudent = new Student(
                studentId,
                name.trim(),
                age,
                email.trim(),
                phone.trim(),
                course.trim(),
                grade.trim(),
                photoPath
        );

        students.add(newStudent);

        System.out.println("Student added successfully.");
        System.out.println("Student ID assigned : " + studentId);
    }

    /**
     * Returns a specific student by student ID.
     * Throws exception if student is not found.
     */
    @Override
    public Student getStudent(String studentId)
            throws StudentNotFoundException {

        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(studentId.trim())) {
                return student;
            }
        }

        throw new StudentNotFoundException(
                "Student with ID " + studentId +
                        " does not exist in the system."
        );
    }

    /**
     * Returns list of all students in the system.
     */
    @Override
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    /**
     * Updates the name of a student.
     */
    @Override
    public void updateName(String studentId, String newName)
            throws StudentNotFoundException, InvalidInputException {

        if (newName == null || newName.trim().isEmpty()) {
            throw new InvalidInputException(
                    "Student name cannot be empty."
            );
        }

        Student student = getStudent(studentId);
        student.setName(newName.trim());
        System.out.println("Student name updated successfully.");
    }

    /**
     * Updates the age of a student.
     */
    @Override
    public void updateAge(String studentId, int newAge)
            throws StudentNotFoundException, InvalidInputException {

        if (newAge <= 0 || newAge > 100) {
            throw new InvalidInputException(
                    "Student age must be between 1 and 100."
            );
        }

        Student student = getStudent(studentId);
        student.setAge(newAge);
        System.out.println("Student age updated successfully.");
    }

    /**
     * Updates the email of a student.
     */
    @Override
    public void updateEmail(String studentId, String newEmail)
            throws StudentNotFoundException, InvalidInputException {

        if (newEmail == null || newEmail.trim().isEmpty()) {
            throw new InvalidInputException(
                    "Student email cannot be empty."
            );
        }

        Student student = getStudent(studentId);
        student.setEmail(newEmail.trim());
        System.out.println("Student email updated successfully.");
    }

    /**
     * Updates the phone of a student.
     */
    @Override
    public void updatePhone(String studentId, String newPhone)
            throws StudentNotFoundException, InvalidInputException {

        if (newPhone == null || newPhone.trim().isEmpty()) {
            throw new InvalidInputException(
                    "Student phone cannot be empty."
            );
        }

        Student student = getStudent(studentId);
        student.setPhone(newPhone.trim());
        System.out.println("Student phone updated successfully.");
    }

    /**
     * Updates the course of a student.
     */
    @Override
    public void updateCourse(String studentId, String newCourse)
            throws StudentNotFoundException, InvalidInputException {

        if (newCourse == null || newCourse.trim().isEmpty()) {
            throw new InvalidInputException(
                    "Student course cannot be empty."
            );
        }

        Student student = getStudent(studentId);
        student.setCourse(newCourse.trim());
        System.out.println("Student course updated successfully.");
    }

    /**
     * Updates the grade of a student.
     */
    @Override
    public void updateGrade(String studentId, String newGrade)
            throws StudentNotFoundException, InvalidInputException {

        if (newGrade == null || newGrade.trim().isEmpty()) {
            throw new InvalidInputException(
                    "Student grade cannot be empty."
            );
        }

        Student student = getStudent(studentId);
        student.setGrade(newGrade.trim());
        System.out.println("Student grade updated successfully.");
    }

    /**
     * Deletes a student from the system.
     */
    @Override
    public void deleteStudent(String studentId)
            throws StudentNotFoundException {

        Student student = getStudent(studentId);
        students.remove(student);
        System.out.println("Student " + studentId +
                " deleted successfully.");
    }

    /**
     * Displays all students in the system
     * in a formatted output.
     */
    @Override
    public void displayAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found in the system.");
            return;
        }

        System.out.println("==============================");
        System.out.println("         All Students        ");
        System.out.println("Total Students : " + students.size());
        System.out.println("==============================");

        for (Student student : students) {
            System.out.println(student.toString());
        }
    }

    /**
     * Displays a specific student by student ID.
     */
    @Override
    public void displayStudent(String studentId)
            throws StudentNotFoundException {

        Student student = getStudent(studentId);
        System.out.println(student.toString());
    }

    /**
     * Returns total number of students in the system.
     * Used in test cases.
     */
    @Override
    public int getTotalStudents() {
        return students.size();
    }
}