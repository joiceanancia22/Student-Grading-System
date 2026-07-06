package com.sgs.studentgradingsystem.main;

import com.sgs.studentgradingsystem.model.*;
import com.sgs.studentgradingsystem.utils.InputValidator;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class MainSystem {
    private Map<String, Faculty> faculties = new HashMap<>();
    private Map<String, Student> students = new HashMap<>();
    private List<Student> studentsList = new ArrayList<>(); 
    private Admin admin = new Admin();

    public MainSystem() {
        loadFacultiesFromFile();
        loadStudentsFromFile();
    }

    public void addFaculty(Faculty faculty) {
        faculties.put(faculty.getEmail(), faculty);
        saveFacultiesToFile();
        System.out.println("Faculty added successfully!");
    }

    public void addStudent(Student student) {
        students.put(student.getEmail(), student);
        saveStudentsToFile();
        System.out.println("Student added successfully!");
    }

    public void viewAllFaculties() {
        System.out.println("===== Faculty List =====");
        faculties.values().forEach(System.out::println);
    }

    public void viewAllStudents() {
        System.out.println("===== Students List =====");
        students.values().forEach(System.out::println);
    }

    private void loadFacultiesFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("faculty.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                Faculty faculty = new Faculty(data[0], data[1], data[2], data[3], data[4]);
                faculties.put(faculty.getEmail(), faculty);
            }
        } catch (IOException e) {
            System.out.println("Error loading faculties from file.");
        }
    }

    private void saveFacultiesToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("faculty.txt"))) {
            for (Faculty faculty : faculties.values()) {
                writer.write(faculty.toFileFormat());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving faculties to file.");
        }
    }

    private void loadStudentsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("student.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                Student student = new Student(data[0], data[1], data[2], Integer.parseInt(data[3]), data[4], data[5], data[6]);
                students.put(student.getEmail(), student);
                studentsList.add(student); 
            }
        } catch (IOException e) {
            System.out.println("Error loading students from file.");
        }
    }

    private void saveStudentsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("student.txt"))) {
            for (Student student : students.values()) {
                writer.write(student.toFileFormat());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving students to file.");
        }
    }

    public static void main(String[] args) {
        MainSystem system = new MainSystem();
        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        System.out.println("===== WELCOME TO THE STUDENT GRADING SYSTEM =====");

        while (!exit) {
            System.out.println("===== MAIN MENU =====");
            System.out.println("1. Login as Admin");
            System.out.println("2. Login as Faculty");
            System.out.println("3. Login as Student");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    system.adminLogin(sc);
                    break;
                case 2:
                    system.facultyLogin(sc);
                    break;
                case 3:
                    system.studentLogin(sc);
                    break;
                case 4:
                    exit = true;
                    System.out.println("Exiting the system!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        sc.close();
    }

    private void adminLogin(Scanner sc) {
        System.out.print("Enter Admin Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Admin Password: ");
        String password = sc.nextLine();

        if (admin.isValidUsername(username) && admin.isValidPassword(password)) {
            System.out.println("Login successful!");
            logLoginDetails("Admin", username);
            adminOperations(sc);
        } else {
            System.out.println("Invalid credentials.");
        }
    }

    private void facultyLogin(Scanner sc) {
        String email = InputValidator.validateEmailInput(sc, "Enter Faculty Email: ");
        String password = InputValidator.validatePasswordInput(sc, "Enter Faculty Password: ");

        Faculty faculty = faculties.get(email);
        if (faculty != null && faculty.getPassword().equals(password)) {
            System.out.println("Login successful!");
            logLoginDetails("Faculty", email);
            facultyOperations(sc, faculty);
        } else {
            System.out.println("Invalid credentials.");
        }
    }

    private void studentLogin(Scanner sc) {
        String email = InputValidator.validateEmailInput(sc, "Enter Student Email: ");
        String password = InputValidator.validatePasswordInput(sc, "Enter Student Password: ");

        Student student = students.get(email);
        if (student != null && student.getPassword().equals(password)) {
            System.out.println("Login successful!");
            logLoginDetails("Student", email);
            studentOperations(sc, student);
        } else {
            System.out.println("Invalid credentials.");
        }
    }

    private void adminOperations(Scanner sc) {
        boolean loop = true;
        while (loop) {
            System.out.println("===== ADMIN DASHBOARD =====");
            System.out.println("1. Add Faculty");
            System.out.println("2. Delete Faculty");
            System.out.println("3. Add Student");
            System.out.println("4. Delete Student");
            System.out.println("5. View All Faculties");
            System.out.println("6. View All Students");
            System.out.println("7. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addFaculty(new Faculty(
                        InputValidator.validateStringInput(sc, "Enter Faculty Name: "),
                        InputValidator.validateEmailInput(sc, "Enter Faculty Email: "),
                        InputValidator.validateStringInput(sc, "Enter Faculty Department: "),
                        InputValidator.validateStringInput(sc, "Enter Faculty Subject: "),
                        InputValidator.validatePasswordInput(sc, "Set a Password: ")
                    ));
                    break;
                case 2:
                    String emailToDelete = InputValidator.validateEmailInput(sc, "Enter Faculty Email to delete: ");
                    faculties.remove(emailToDelete);
                    System.out.println("Faculty deleted successfully.");
                    break;
                case 3:
                    addStudent(new Student(
                        InputValidator.validateStringInput(sc, "Enter Student Name: "),
                        InputValidator.validateEmailInput(sc, "Enter Student Email: "),
                        InputValidator.validateStringInput(sc, "Enter Student Department: "),
                        InputValidator.validateIntegerInput(sc, "Enter Student Joining Year: ", 1900, 2100),
                        InputValidator.validateDOBInput(sc, "Enter Student Date of Birth (DOB): "),
                        InputValidator.validateStringInput(sc, "Enter Student Gender: "),
                        InputValidator.validatePasswordInput(sc, "Set a Password: ")
                    ));
                    break;
                case 4:
                    String studentEmailToDelete = InputValidator.validateEmailInput(sc, "Enter Student Email to delete: ");
                    students.remove(studentEmailToDelete);
                    System.out.println("Student deleted successfully.");
                    break;
                case 5:
                    viewAllFaculties();
                    break;
                case 6:
                    viewAllStudents();
                    break;
                case 7:
                    loop = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        }
    }

    private void facultyOperations(Scanner sc, Faculty faculty) {
        boolean loop = true;
        while (loop) {
            System.out.println("===== FACULTY DASHBOARD =====");
            System.out.println("1. View Profile");
            System.out.println("2. Set Grades for Students");
            System.out.println("3. View Students' Grades");
            System.out.println("4. Review Revaluation Requests");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Profile: " + faculty);
                    break;
                case 2:
                    setGrades(sc, faculty);
                    break;
                case 3:
                    viewStudentGrades(sc, faculty);
                    break;
                case 4:
                    reviewRevaluationRequests(sc);
                    break;
                case 5:
                    loop = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        }
    }

    private void studentOperations(Scanner sc, Student student) {
        boolean loop = true;
        while (loop) {
            System.out.println("===== STUDENT DASHBOARD =====");
            System.out.println("1. View Profile");
            System.out.println("2. View Grades");
            System.out.println("3. Apply for Revaluation");
            System.out.println("4. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Profile: " + student);
                    break;
                case 2:
                    viewGrades(student);
                    break;
                
                case 3:
                    applyForRevaluation(sc, student);
                    break;
                case 4:
                    loop = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        }
    }

    private void setGrades(Scanner sc, Faculty faculty) {
        System.out.print("Enter student's email: ");
        String studentEmail = sc.nextLine().trim();  
        Student student = students.get(studentEmail);

        if (student != null) {
            faculty.setGrades(sc, student); 
        } else {
            System.out.println("Student not found.");
        }
    }

    private void viewStudentGrades(Scanner sc, Faculty faculty) {
        System.out.print("Enter student's email: ");
        String studentEmail = sc.nextLine().trim();
        Student student = findStudentByEmail(studentEmail);  // Use email for finding student

        if (student != null) {
            faculty.viewStudentGrades(student);  // Pass the found student to faculty method
        } else {
            System.out.println("Student not found.");
        }
    }

    // Method to find student by email in the student database or list
    private Student findStudentByEmail(String email) {
        for (Student student : studentsList) {  
            if (student.getEmail().equalsIgnoreCase(email)) {
                return student;
            }
        }
        return null;  
    }


    public void reviewRevaluationRequests(Scanner sc) {
        System.out.print("Enter student's email: ");
        String studentEmail = sc.nextLine().trim();

        Student student = findStudentByEmail(studentEmail);
        if (student != null) {
            HashMap<String, RevaluationRequest> requests = student.getRevaluationRequests();
            if (requests.isEmpty()) {
                System.out.println("No revaluation requests found for " + student.getName());
            } else {
                for (RevaluationRequest request : requests.values()) {
                    System.out.println("Revaluation request for course: " + request.getCourse());
                    System.out.println("Current Grade: " + request.getCurrentGrade());
                }
            }
        } else {
            System.out.println("Student not found.");
        }
    }

    private Student findStudentByName(String studentName) {
        for (Student student : studentsList) { 
            if (student.getName().equalsIgnoreCase(studentName)) {
                return student;
            }
        }
        return null; 
    }

    private static void viewGrades(Student student) {
        HashMap<String, String> grades = student.getGrades();
        System.out.println("Grades for " + student.getName() + ":");
        grades.forEach((course, grade) -> System.out.println(course + ": " + grade));

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("grades_report.txt", true))) {
            writer.write("Grades for " + student.getName() + ":\n");
            grades.forEach((course, grade) -> {
                try {
                    writer.write(course + ": " + grade + "\n");
                } catch (IOException e) {
                    System.out.println("Error writing grade to file for course: " + course + " - " + e.getMessage());
                }
            });
            writer.write("\n");
            System.out.println("Grades report updated in the file.");
        } catch (IOException e) {
            System.out.println("Error writing grades to file: " + e.getMessage());
        }
    }

    

    private static void applyForRevaluation(Scanner sc, Student student) {
        String course = InputValidator.validateStringInput(sc, "Enter the course for revaluation: ");
        student.applyForRevaluation(course, course, 0);
        
    }

    private void logLoginDetails(String userType, String identifier) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("login_history.txt", true))) {
            String dateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            writer.write(userType + " " + identifier + " logged in at " + dateTime);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error logging login details.");
        }
    }
}
