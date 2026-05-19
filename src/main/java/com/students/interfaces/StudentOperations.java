package com.student.interfaces;

import com.student.exceptions.InvalidInputException;
import com.student.exceptions.StudentAlreadyExistsException;
import com.student.exceptions.StudentNotFoundException;
import com.student.models.Student;
import java.util.ArrayList;

/**
 * Defines all operations that can be performed on students.
 * StudentService must implement all these methods.
 */
public interface StudentOperations {

    // add a new student to the system
    void addStudent(String name, int age, String email,
                    String phone, String course, String grade,
                    String photoPath)
            throws StudentAlreadyExistsException, InvalidInputException;

    // get a specific student by student ID
    Student getStudent(String studentId)
            throws StudentNotFoundException;

    // get list of all students
    ArrayList<Student> getAllStudents();

    // update student name
    void updateName(String studentId, String newName)
            throws StudentNotFoundException, InvalidInputException;

    // update student age
    void updateAge(String studentId, int newAge)
            throws StudentNotFoundException, InvalidInputException;

    // update student email
    void updateEmail(String studentId, String newEmail)
            throws StudentNotFoundException, InvalidInputException;

    // update student phone
    void updatePhone(String studentId, String newPhone)
            throws StudentNotFoundException, InvalidInputException;

    // update student course
    void updateCourse(String studentId, String newCourse)
            throws StudentNotFoundException, InvalidInputException;

    // update student grade
    void updateGrade(String studentId, String newGrade)
            throws StudentNotFoundException, InvalidInputException;

    // delete a student from the system
    void deleteStudent(String studentId)
            throws StudentNotFoundException;

    // display all students
    void displayAllStudents();

    // display a specific student
    void displayStudent(String studentId)
            throws StudentNotFoundException;

    // get total number of students
    int getTotalStudents();
}