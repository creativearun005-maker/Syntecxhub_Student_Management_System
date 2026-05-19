package com.student.utils;

/**
 * Utility class that provides input validation methods.
 * Used across the system to validate user inputs
 * before processing them.
 * All methods return true if input is valid
 * and false if input is invalid.
 */
public class InputValidator {

    /**
     * Checks if the given input string is not null and not empty.
     */
    public boolean isValidInput(String input) {
        return input != null && !input.trim().isEmpty();
    }

    /**
     * Checks if the given name is valid.
     * Name must contain only letters and spaces.
     * Supports names with spaces like Arun Kumar.
     */
    public boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        return name.trim().matches("[a-zA-Z ]+");
    }

    /**
     * Checks if the given age is valid.
     * Age must be between 1 and 100.
     */
    public boolean isValidAge(int age) {
        return age > 0 && age <= 100;
    }

    /**
     * Checks if the given email is valid.
     * Email must contain @ and a dot after @.
     */
    public boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return email.trim().matches(
                "[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}"
        );
    }

    /**
     * Checks if the given phone number is valid.
     * Phone must contain exactly 10 digits.
     */
    public boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        return phone.trim().matches("[0-9]{10}");
    }

    /**
     * Checks if the given course is valid.
     * Course must not be empty.
     */
    public boolean isValidCourse(String course) {
        return course != null && !course.trim().isEmpty();
    }

    /**
     * Checks if the given grade is valid.
     * Valid grades are A, B, C, D, F.
     */
    public boolean isValidGrade(String grade) {
        if (grade == null || grade.trim().isEmpty()) {
            return false;
        }
        return grade.trim().matches("[AaBbCcDdFf]");
    }

    /**
     * Checks if the given student ID is in valid format.
     * Valid format is STU-001, STU-002 etc.
     */
    public boolean isValidStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            return false;
        }
        return studentId.trim().matches("STU-[0-9]{3}");
    }

    /**
     * Checks if the given menu choice is valid.
     * Choice must be a number between min and max.
     */
    public boolean isValidMenuChoice(int choice, int min, int max) {
        return choice >= min && choice <= max;
    }
}