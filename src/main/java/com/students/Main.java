package com.student;

import com.student.menu.MenuHandler;

/**
 * Entry point of the Student Management System.
 * Creates a MenuHandler and starts the system.
 */
public class Main {

    public static void main(String[] args) {

        // create menu handler
        MenuHandler menuHandler = new MenuHandler();

        // start the system
        menuHandler.start();
    }
}