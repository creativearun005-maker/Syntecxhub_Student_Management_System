package com.student.menu;

import com.student.exceptions.InvalidInputException;
import com.student.exceptions.StudentAlreadyExistsException;
import com.student.exceptions.StudentNotFoundException;
import com.student.models.Student;
import com.student.services.StudentService;
import com.student.utils.InputValidator;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.FileDialog;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.MediaTracker;
import java.awt.Panel;
import java.awt.ScrollPane;
import java.awt.Toolkit;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Handles all menu related operations.
 * Shows menu to user and reads their choices.
 * Routes each choice to the appropriate service method.
 */
public class MenuHandler {

    /* Needed Objects */
    private StudentService studentService;
    private InputValidator inputValidator;
    private Scanner scanner;

    // Constructor
    public MenuHandler() {
        this.studentService = new StudentService();
        this.inputValidator = new InputValidator();
        this.scanner        = new Scanner(System.in);
    }

    /**
     * Starts the main menu loop.
     * Keeps running until user selects exit.
     */
    public void start() {

        System.out.println("-----------------------------");
        System.out.println("  STUDENT MANAGEMENT SYSTEM  ");
        System.out.println("-----------------------------");

        while (true) {

            displayMainMenu();

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
                choice = -1;
            }

            switch (choice) {

                case 1:
                    handleAddStudent();
                    break;

                case 2:
                    handleViewAllStudents();
                    break;

                case 3:
                    handleSearchStudent();
                    break;

                case 4:
                    handleUpdateStudent();
                    break;

                case 5:
                    handleDeleteStudent();
                    break;

                case 6:
                    System.out.println("------------------------");
                    System.out.println("Thank you for using Student");
                    System.out.println("Management System. Goodbye!");
                    System.out.println("------------------------");
                    return;

                default:
                    System.out.println("Invalid choice. Please enter" +
                            " a number between 1 and 6.");
                    break;
            }
        }
    }

    /**
     * Displays the main menu to the user.
     */
    private void displayMainMenu() {

        System.out.println();
        System.out.println("------------------------");
        System.out.println("     MAIN MENU          ");
        System.out.println("------------------------");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.println("------------------------");
        System.out.print("Enter Your Choice : ");
    }

    /**
     * Handles adding a new student.
     * Reads all student details from user
     * and opens file browser for photo selection.
     */
    private void handleAddStudent() {

        System.out.println();
        System.out.println("------------------------------");
        System.out.println("         Add Student         ");
        System.out.println("------------------------------");

        // read name
        System.out.print("Enter Name         : ");
        String name = scanner.nextLine().trim();
        if (!inputValidator.isValidName(name)) {
            System.out.println("Error: Name must contain" +
                    " only letters and spaces.");
            return;
        }

        // read age
        System.out.print("Enter Age          : ");
        int age;
        try {
            age = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for age.");
            return;
        }
        if (!inputValidator.isValidAge(age)) {
            System.out.println("Error: Age must be between 1 and 100.");
            return;
        }

        // read email
        System.out.print("Enter Email        : ");
        String email = scanner.nextLine().trim();
        if (!inputValidator.isValidEmail(email)) {
            System.out.println("Error: Please enter a valid email address.");
            return;
        }

        // read phone
        System.out.print("Enter Phone        : ");
        String phone = scanner.nextLine().trim();
        if (!inputValidator.isValidPhone(phone)) {
            System.out.println("Error: Phone must contain exactly 10 digits.");
            return;
        }

        // read course
        System.out.print("Enter Course       : ");
        String course = scanner.nextLine().trim();
        if (!inputValidator.isValidCourse(course)) {
            System.out.println("Error: Course cannot be empty.");
            return;
        }

        // read grade
        System.out.print("Enter Grade (A-F)  : ");
        String grade = scanner.nextLine().trim();
        if (!inputValidator.isValidGrade(grade)) {
            System.out.println("Error: Grade must be A, B, C, D or F.");
            return;
        }

        // open file browser for photo selection
        String photoPath = openPhotoDialog();

        // add student to the system
        try {
            studentService.addStudent(
                    name, age, email, phone, course, grade, photoPath
            );
        } catch (StudentAlreadyExistsException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Opens a file browser dialog for user to select student photo.
     * User does not need to type any path.
     * Returns the selected file path or empty string if cancelled.
     */
    private String openPhotoDialog() {

        System.out.println("A file browser will open." +
                " Please select student photo,\nPlease use JPG, JPEG, PNG, BMP, GIF or JFIF format..");

        // create a hidden frame just to attach file dialog
        Frame hiddenFrame = new Frame();
        hiddenFrame.setVisible(true);
        hiddenFrame.toFront();
        hiddenFrame.requestFocus();

        // open file browser dialog
        FileDialog fileDialog = new FileDialog(
                hiddenFrame,
                "Select Student Photo",
                FileDialog.LOAD
        );

        // filter to show only image files
        fileDialog.setFilenameFilter((dir, name) ->
                name.toLowerCase().endsWith(".jpg")  ||
                        name.toLowerCase().endsWith(".jpeg") ||
                        name.toLowerCase().endsWith(".png")
        );

        fileDialog.setAlwaysOnTop(true);
        fileDialog.setVisible(true);

        // get selected file path
        String directory = fileDialog.getDirectory();
        String fileName  = fileDialog.getFile();

        // dispose hidden frame
        hiddenFrame.dispose();

        // check if user selected a file or cancelled
        if (directory == null || fileName == null) {
            System.out.println("No photo selected. Student" +
                    " will be added without photo.");
            return "";
        }

        String fullPath = directory + fileName;

// validate file format after selection
        String lowerFileName = fileName.toLowerCase();

        if (lowerFileName.endsWith(".avif") ||
                lowerFileName.endsWith(".webp") ||
                lowerFileName.endsWith(".svg")  ||
                lowerFileName.endsWith(".tiff") ||
                lowerFileName.endsWith(".heic")) {

            System.out.println("Sorry! This photo format is not supported.");
            System.out.println("Please use JPG, JPEG, PNG, BMP, GIF or JFIF format.");
            System.out.println("Student will be added without photo.");
            return "";
        }

        System.out.println("Photo selected successfully.");
        return fullPath;
    }

    /**
     * Handles viewing all students.
     * Shows text data in terminal and
     * opens AWT frame with photos.
     */
    private void handleViewAllStudents() {

        System.out.println();

        // show text data in terminal
        studentService.displayAllStudents();

        // open AWT frame with photos
        openStudentViewFrame();
    }

    /**
     * Opens a separate AWT frame showing
     * all students with their photos.
     * Frame height is dynamic based on number of students.
     * ScrollPane handles overflow when students are more.
     */
    private void openStudentViewFrame() {

        ArrayList<Student> students = studentService.getAllStudents();

        if (students.isEmpty()) {
            return;
        }

        // calculate frame height dynamically
        int perStudentHeight = 220;
        int minHeight        = 300;
        int maxHeight        = 650;
        int calculatedHeight = students.size() * perStudentHeight;
        int frameHeight      = Math.min(
                Math.max(calculatedHeight, minHeight),
                maxHeight
        );

        // create main frame
        Frame frame = new Frame("All Students");
        frame.setSize(700, frameHeight);
        frame.setResizable(false);
        frame.setAlwaysOnTop(true);
        frame.setBackground(new Color(245, 245, 245));

        // create scroll pane to handle overflow
        ScrollPane scrollPane = new ScrollPane(
                ScrollPane.SCROLLBARS_AS_NEEDED
        );

        // create main panel to hold all student panels
        Panel mainPanel = new Panel();
        mainPanel.setLayout(
                new java.awt.GridLayout(students.size(), 1, 0, 10)
        );
        mainPanel.setBackground(new Color(245, 245, 245));

        // create a panel for each student
        for (Student student : students) {
            Panel studentPanel = createStudentPanel(student);
            mainPanel.add(studentPanel);
        }

        scrollPane.add(mainPanel);
        frame.add(scrollPane);

        // close frame when X is clicked
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        });

        frame.setVisible(true);
    }


    /**
     * Opens a separate AWT frame showing
     * a single searched student with their photo.
     */
    private void openSingleStudentFrame(Student student) {

        // create main frame
        Frame frame = new Frame("Student Details - " + student.getName());
        frame.setSize(700, 280);
        frame.setResizable(false);
        frame.setAlwaysOnTop(true);
        frame.setBackground(new Color(245, 245, 245));

        // create student panel
        Panel studentPanel = createStudentPanel(student);

        // add panel to frame
        frame.add(studentPanel);

        // close frame when X is clicked
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        });

        frame.setVisible(true);
    }

    /**
     * Creates a panel for a single student showing
     * their photo and details side by side.
     */
    private Panel createStudentPanel(Student student) {

        // outer panel for this student
        Panel panel = new Panel();
        panel.setLayout(new java.awt.BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);

        // photo canvas on the left
        Canvas photoCanvas = new Canvas() {
            public void paint(Graphics g) {

                // draw background
                g.setColor(new Color(220, 220, 220));
                g.fillRect(0, 0, 160, 200);

                // check if photo path exists
                if (student.getPhotoPath() != null
                        && !student.getPhotoPath().isEmpty()) {

                    File photoFile = new File(student.getPhotoPath());

                    if (photoFile.exists()) {

                        // load image
                        Image photo = Toolkit.getDefaultToolkit()
                                .getImage(student.getPhotoPath());

                        // wait for image to fully load
                        MediaTracker tracker = new MediaTracker(this);
                        tracker.addImage(photo, 0);
                        try {
                            tracker.waitForAll();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }

                        // draw image
                        g.drawImage(photo, 5, 5, 150, 190, this);

                    } else {
                        // photo file not found
                        g.setColor(Color.DARK_GRAY);
                        g.setFont(new Font("Arial", Font.BOLD, 11));
                        g.drawString("Photo not found", 25, 100);
                    }

                } else {
                    // no photo added
                    g.setColor(Color.DARK_GRAY);
                    g.setFont(new Font("Arial", Font.BOLD, 13));
                    g.drawString("No Photo", 45, 100);
                }
            }
        };
        photoCanvas.setSize(160, 200);

        // details panel on the right
        Panel detailsPanel = new Panel();
        detailsPanel.setLayout(
                new java.awt.GridLayout(7, 1, 0, 6)
        );
        detailsPanel.setBackground(Color.WHITE);

        // define font for labels
        Font labelFont = new Font("Arial", Font.BOLD, 13);

        // create labels for each detail
        java.awt.Label idLabel = new java.awt.Label(
                "Student ID  : " + student.getStudentId()
        );
        java.awt.Label nameLabel = new java.awt.Label(
                "Name        : " + student.getName()
        );
        java.awt.Label ageLabel = new java.awt.Label(
                "Age         : " + student.getAge()
        );
        java.awt.Label emailLabel = new java.awt.Label(
                "Email       : " + student.getEmail()
        );
        java.awt.Label phoneLabel = new java.awt.Label(
                "Phone       : " + student.getPhone()
        );
        java.awt.Label courseLabel = new java.awt.Label(
                "Course      : " + student.getCourse()
        );
        java.awt.Label gradeLabel = new java.awt.Label(
                "Grade       : " + student.getGrade()
        );

        // set font for all labels
        idLabel.setFont(labelFont);
        nameLabel.setFont(labelFont);
        ageLabel.setFont(labelFont);
        emailLabel.setFont(labelFont);
        phoneLabel.setFont(labelFont);
        courseLabel.setFont(labelFont);
        gradeLabel.setFont(labelFont);

        // add labels to details panel
        detailsPanel.add(idLabel);
        detailsPanel.add(nameLabel);
        detailsPanel.add(ageLabel);
        detailsPanel.add(emailLabel);
        detailsPanel.add(phoneLabel);
        detailsPanel.add(courseLabel);
        detailsPanel.add(gradeLabel);

        // add photo and details to student panel
        panel.add(photoCanvas, java.awt.BorderLayout.WEST);
        panel.add(detailsPanel, java.awt.BorderLayout.CENTER);

        return panel;
    }

    /**
     * Handles searching a student by ID.
     * Shows student details in terminal and
     * opens AWT frame showing that specific student.
     */
    private void handleSearchStudent() {

        System.out.println();
        System.out.println("------------------------------");
        System.out.println("       Search Student        ");
        System.out.println("------------------------------");
        System.out.print("Enter Student ID   : ");
        String studentId = scanner.nextLine().trim();

        try {
            // show in terminal
            studentService.displayStudent(studentId);

            // get student object
            Student student = studentService.getStudent(studentId);

            // open frame for this specific student
            openSingleStudentFrame(student);

        } catch (StudentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Handles updating a student.
     * Shows sub menu for update options.
     */
    private void handleUpdateStudent() {

        System.out.println();
        System.out.println("------------------------------");
        System.out.println("       Update Student        ");
        System.out.println("------------------------------");
        System.out.print("Enter Student ID   : ");
        String studentId = scanner.nextLine().trim();

        // check if student exists first
        try {
            studentService.getStudent(studentId);
        } catch (StudentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        // show update sub menu
        displayUpdateMenu();

        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number.");
            return;
        }

        try {
            switch (choice) {

                case 1:
                    System.out.print("Enter New Name     : ");
                    String newName = scanner.nextLine().trim();
                    if (!inputValidator.isValidName(newName)) {
                        System.out.println("Error: Name must contain" +
                                " only letters and spaces.");
                        return;
                    }
                    studentService.updateName(studentId, newName);
                    break;

                case 2:
                    System.out.print("Enter New Age      : ");
                    int newAge;
                    try {
                        newAge = Integer.parseInt(
                                scanner.nextLine().trim()
                        );
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Please enter" +
                                " a valid number for age.");
                        return;
                    }
                    if (!inputValidator.isValidAge(newAge)) {
                        System.out.println("Error: Age must be" +
                                " between 1 and 100.");
                        return;
                    }
                    studentService.updateAge(studentId, newAge);
                    break;

                case 3:
                    System.out.print("Enter New Email    : ");
                    String newEmail = scanner.nextLine().trim();
                    if (!inputValidator.isValidEmail(newEmail)) {
                        System.out.println("Error: Please enter" +
                                " a valid email address.");
                        return;
                    }
                    studentService.updateEmail(studentId, newEmail);
                    break;

                case 4:
                    System.out.print("Enter New Phone    : ");
                    String newPhone = scanner.nextLine().trim();
                    if (!inputValidator.isValidPhone(newPhone)) {
                        System.out.println("Error: Phone must contain" +
                                " exactly 10 digits.");
                        return;
                    }
                    studentService.updatePhone(studentId, newPhone);
                    break;

                case 5:
                    System.out.print("Enter New Course   : ");
                    String newCourse = scanner.nextLine().trim();
                    if (!inputValidator.isValidCourse(newCourse)) {
                        System.out.println("Error: Course cannot be empty.");
                        return;
                    }
                    studentService.updateCourse(studentId, newCourse);
                    break;

                case 6:
                    System.out.print("Enter New Grade    : ");
                    String newGrade = scanner.nextLine().trim();
                    if (!inputValidator.isValidGrade(newGrade)) {
                        System.out.println("Error: Grade must be" +
                                " A, B, C, D or F.");
                        return;
                    }
                    studentService.updateGrade(studentId, newGrade);
                    break;

                case 7:
                    // open file browser to update photo
                    String newPhotoPath = openPhotoDialog();
                    if (!newPhotoPath.isEmpty()) {
                        try {
                            Student s = studentService.getStudent(studentId);
                            s.setPhotoPath(newPhotoPath);
                            System.out.println("Photo updated successfully.");
                        } catch (StudentNotFoundException ex) {
                            System.out.println("Error: " + ex.getMessage());
                        }
                    }
                    break;

                case 8:
                    System.out.println("Update cancelled.");
                    break;

                default:
                    System.out.println("Invalid choice.");
                    break;
            }

        } catch (StudentNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Displays the update sub menu.
     */
    private void displayUpdateMenu() {

        System.out.println();
        System.out.println("------------------------------");
        System.out.println("      What to Update?        ");
        System.out.println("------------------------------");
        System.out.println("1. Update Name");
        System.out.println("2. Update Age");
        System.out.println("3. Update Email");
        System.out.println("4. Update Phone");
        System.out.println("5. Update Course");
        System.out.println("6. Update Grade");
        System.out.println("7. Update Photo");
        System.out.println("8. Cancel");
        System.out.println("------------------------------");
        System.out.print("Enter Your Choice : ");
    }

    /**
     * Handles deleting a student.
     * Asks for confirmation before deleting.
     */
    private void handleDeleteStudent() {

        System.out.println();
        System.out.println("------------------------------");
        System.out.println("       Delete Student        ");
        System.out.println("------------------------------");
        System.out.print("Enter Student ID   : ");
        String studentId = scanner.nextLine().trim();

        // check if student exists and show details
        try {
            studentService.displayStudent(studentId);
        } catch (StudentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        // ask for confirmation
        System.out.println();
        System.out.println("Are you sure you want to delete?");
        System.out.println("1. Yes Delete");
        System.out.println("2. No Cancel");
        System.out.print("Enter Your Choice : ");

        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number.");
            return;
        }

        if (choice == 1) {
            try {
                studentService.deleteStudent(studentId);
            } catch (StudentNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Delete cancelled.");
        }
    }
}