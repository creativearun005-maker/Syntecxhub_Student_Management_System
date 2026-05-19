package com.student.exceptions;

/**
 * Thrown when trying to add a student that already exists.
 */
public class StudentAlreadyExistsException extends Exception {

    public StudentAlreadyExistsException(String message) {
        super(message);
    }
}