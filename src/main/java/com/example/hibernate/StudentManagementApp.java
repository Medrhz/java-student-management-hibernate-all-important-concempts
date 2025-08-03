package com.example.hibernate;

import com.example.hibernate.dao.StudentDAO;
import com.example.hibernate.dao.AddressDAO;
import com.example.hibernate.dao.CourseDAO;
import com.example.hibernate.model.Student;
import com.example.hibernate.model.Address;
import com.example.hibernate.model.Course;
import com.example.hibernate.util.HibernateUtil;

import java.util.List;
import java.util.Scanner;

/**
 * Main application class for Student Management System using Hibernate
 * Provides a console-based interface for managing students, addresses, and courses
 */
public class StudentManagementApp {
    
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();
    private static final AddressDAO addressDAO = new AddressDAO();
    private static final CourseDAO courseDAO = new CourseDAO();
    
    public static void main(String[] args) {
        System.out.println("=== Student Management System (Hibernate Version) ===");
        System.out.println("Welcome to the Student Management System!");
        
        // Test Hibernate configuration
        if (!HibernateUtil.testConfiguration()) {
            System.err.println("Failed to initialize Hibernate. Please check your configuration.");
            return;
        }
        
        // Main application loop
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    studentManagementMenu();
                    break;
                case 2:
                    courseManagementMenu();
                    break;
                case 3:
                    enrollmentManagementMenu();
                    break;
                case 4:
                    displayAllData();
                    break;
                case 5:
                    displayStatistics();
                    break;
                case 0:
                    running = false;
                    System.out.println("Thank you for using Student Management System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        
        // Shutdown Hibernate
        HibernateUtil.shutdown();
        scanner.close();
    }
    
    /**
     * Display main menu
     */
    private static void displayMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Display All Data");
        System.out.println("5. Display Statistics");
        System.out.println("0. Exit");
        System.out.println("==================");
    }
    
    /**
     * Student management submenu
     */
    private static void studentManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== STUDENT MANAGEMENT ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. View Student by ID");
            System.out.println("4. Search Students by Name");
            System.out.println("5. Update Student");
            System.out.println("6. Delete Student");
            System.out.println("7. Add Address to Student");
            System.out.println("0. Back to Main Menu");
            System.out.println("==========================");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    viewStudentById();
                    break;
                case 4:
                    searchStudentsByName();
                    break;
                case 5:
                    updateStudent();
                    break;
                case 6:
                    deleteStudent();
                    break;
                case 7:
                    addAddressToStudent();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    /**
     * Course management submenu
     */
    private static void courseManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== COURSE MANAGEMENT ===");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. View Course by ID");
            System.out.println("4. Search Courses by Title");
            System.out.println("5. Update Course");
            System.out.println("6. Delete Course");
            System.out.println("0. Back to Main Menu");
            System.out.println("=========================");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addCourse();
                    break;
                case 2:
                    viewAllCourses();
                    break;
                case 3:
                    viewCourseById();
                    break;
                case 4:
                    searchCoursesByTitle();
                    break;
                case 5:
                    updateCourse();
                    break;
                case 6:
                    deleteCourse();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    /**
     * Enrollment management submenu
     */
    private static void enrollmentManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== ENROLLMENT MANAGEMENT ===");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. Remove Student from Course");
            System.out.println("3. View Student's Courses");
            System.out.println("4. View Course's Students");
            System.out.println("0. Back to Main Menu");
            System.out.println("=============================");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    enrollStudentInCourse();
                    break;
                case 2:
                    removeStudentFromCourse();
                    break;
                case 3:
                    viewStudentCourses();
                    break;
                case 4:
                    viewCourseStudents();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    // Student Management Methods
    
    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        String name = getStringInput("Enter student name: ");
        String email = getStringInput("Enter student email: ");
        
        Student student = new Student(name, email);
        if (studentDAO.saveStudent(student)) {
            System.out.println("Student added successfully with ID: " + student.getId());
            
            String addAddress = getStringInput("Do you want to add an address for this student? (y/n): ");
            if (addAddress.toLowerCase().startsWith("y")) {
                addAddressToStudentById(student.getId());
            }
        } else {
            System.out.println("Failed to add student.");
        }
    }
    
    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");
        List<Student> students = studentDAO.getAllStudents();
        
        if (students == null || students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student student : students) {
                System.out.println(student);
                if (student.getAddress() != null) {
                    System.out.println("  Address: " + student.getAddress());
                }
                System.out.println("  Enrolled in " + student.getCourses().size() + " courses");
                System.out.println();
            }
        }
    }
    
    private static void viewStudentById() {
        System.out.println("\n--- View Student by ID ---");
        Long id = getLongInput("Enter student ID: ");
        
        Student student = studentDAO.getStudentById(id);
        if (student != null) {
            System.out.println("Student found: " + student);
            if (student.getAddress() != null) {
                System.out.println("Address: " + student.getAddress());
            }
            System.out.println("Enrolled courses:");
            for (Course course : student.getCourses()) {
                System.out.println("  " + course);
            }
        } else {
            System.out.println("Student with ID " + id + " not found.");
        }
    }
    
    private static void searchStudentsByName() {
        System.out.println("\n--- Search Students by Name ---");
        String name = getStringInput("Enter name to search for: ");
        
        List<Student> students = studentDAO.getStudentsByName(name);
        if (students == null || students.isEmpty()) {
            System.out.println("No students found with name containing: " + name);
        } else {
            System.out.println("Students found:");
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }
    
    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        Long id = getLongInput("Enter student ID to update: ");
        
        Student existingStudent = studentDAO.getStudentById(id);
        if (existingStudent == null) {
            System.out.println("Student with ID " + id + " not found.");
            return;
        }
        
        System.out.println("Current student: " + existingStudent);
        String name = getStringInput("Enter new name (or press Enter to keep current): ");
        String email = getStringInput("Enter new email (or press Enter to keep current): ");
        
        if (!name.trim().isEmpty()) {
            existingStudent.setName(name);
        }
        if (!email.trim().isEmpty()) {
            existingStudent.setEmail(email);
        }
        
        if (studentDAO.updateStudent(existingStudent)) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Failed to update student.");
        }
    }
    
    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        Long id = getLongInput("Enter student ID to delete: ");
        
        Student student = studentDAO.getStudentById(id);
        if (student == null) {
            System.out.println("Student with ID " + id + " not found.");
            return;
        }
        
        System.out.println("Student to delete: " + student);
        String confirm = getStringInput("Are you sure you want to delete this student? (y/n): ");
        
        if (confirm.toLowerCase().startsWith("y")) {
            if (studentDAO.deleteStudent(id)) {
                System.out.println("Student deleted successfully.");
            } else {
                System.out.println("Failed to delete student.");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    private static void addAddressToStudent() {
        System.out.println("\n--- Add Address to Student ---");
        Long studentId = getLongInput("Enter student ID: ");
        
        Student student = studentDAO.getStudentById(studentId);
        if (student == null) {
            System.out.println("Student with ID " + studentId + " not found.");
            return;
        }
        
        if (student.getAddress() != null) {
            System.out.println("Student already has an address: " + student.getAddress());
            return;
        }
        
        addAddressToStudentById(studentId);
    }
    
    private static void addAddressToStudentById(Long studentId) {
        String street = getStringInput("Enter street: ");
        String city = getStringInput("Enter city: ");
        String zipCode = getStringInput("Enter zip code: ");
        
        Address address = new Address(street, city, zipCode);
        if (addressDAO.addAddressToStudent(studentId, address)) {
            System.out.println("Address added successfully with ID: " + address.getId());
        } else {
            System.out.println("Failed to add address.");
        }
    }
    
    // Course Management Methods
    
    private static void addCourse() {
        System.out.println("\n--- Add New Course ---");
        String title = getStringInput("Enter course title: ");
        String code = getStringInput("Enter course code: ");
        
        Course course = new Course(title, code);
        if (courseDAO.saveCourse(course)) {
            System.out.println("Course added successfully with ID: " + course.getId());
        } else {
            System.out.println("Failed to add course.");
        }
    }
    
    private static void viewAllCourses() {
        System.out.println("\n--- All Courses ---");
        List<Course> courses = courseDAO.getAllCourses();
        
        if (courses == null || courses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            for (Course course : courses) {
                System.out.println(course);
                System.out.println("  Enrolled students: " + course.getStudents().size());
                System.out.println();
            }
        }
    }
    
    private static void viewCourseById() {
        System.out.println("\n--- View Course by ID ---");
        Long id = getLongInput("Enter course ID: ");
        
        Course course = courseDAO.getCourseById(id);
        if (course != null) {
            System.out.println("Course found: " + course);
            System.out.println("Enrolled students:");
            for (Student student : course.getStudents()) {
                System.out.println("  " + student);
            }
        } else {
            System.out.println("Course with ID " + id + " not found.");
        }
    }
    
    private static void searchCoursesByTitle() {
        System.out.println("\n--- Search Courses by Title ---");
        String title = getStringInput("Enter title to search for: ");
        
        List<Course> courses = courseDAO.getCoursesByTitle(title);
        if (courses == null || courses.isEmpty()) {
            System.out.println("No courses found with title containing: " + title);
        } else {
            System.out.println("Courses found:");
            for (Course course : courses) {
                System.out.println(course);
            }
        }
    }
    
    private static void updateCourse() {
        System.out.println("\n--- Update Course ---");
        Long id = getLongInput("Enter course ID to update: ");
        
        Course existingCourse = courseDAO.getCourseById(id);
        if (existingCourse == null) {
            System.out.println("Course with ID " + id + " not found.");
            return;
        }
        
        System.out.println("Current course: " + existingCourse);
        String title = getStringInput("Enter new title (or press Enter to keep current): ");
        String code = getStringInput("Enter new code (or press Enter to keep current): ");
        
        if (!title.trim().isEmpty()) {
            existingCourse.setTitle(title);
        }
        if (!code.trim().isEmpty()) {
            existingCourse.setCode(code);
        }
        
        if (courseDAO.updateCourse(existingCourse)) {
            System.out.println("Course updated successfully.");
        } else {
            System.out.println("Failed to update course.");
        }
    }
    
    private static void deleteCourse() {
        System.out.println("\n--- Delete Course ---");
        Long id = getLongInput("Enter course ID to delete: ");
        
        Course course = courseDAO.getCourseById(id);
        if (course == null) {
            System.out.println("Course with ID " + id + " not found.");
            return;
        }
        
        System.out.println("Course to delete: " + course);
        String confirm = getStringInput("Are you sure you want to delete this course? (y/n): ");
        
        if (confirm.toLowerCase().startsWith("y")) {
            if (courseDAO.deleteCourse(id)) {
                System.out.println("Course deleted successfully.");
            } else {
                System.out.println("Failed to delete course.");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    // Enrollment Management Methods
    
    private static void enrollStudentInCourse() {
        System.out.println("\n--- Enroll Student in Course ---");
        Long studentId = getLongInput("Enter student ID: ");
        Long courseId = getLongInput("Enter course ID: ");
        
        if (studentDAO.enrollStudentInCourse(studentId, courseId)) {
            System.out.println("Enrollment successful.");
        } else {
            System.out.println("Enrollment failed.");
        }
    }
    
    private static void removeStudentFromCourse() {
        System.out.println("\n--- Remove Student from Course ---");
        Long studentId = getLongInput("Enter student ID: ");
        Long courseId = getLongInput("Enter course ID: ");
        
        if (studentDAO.removeStudentFromCourse(studentId, courseId)) {
            System.out.println("Student removed from course successfully.");
        } else {
            System.out.println("Failed to remove student from course.");
        }
    }
    
    private static void viewStudentCourses() {
        System.out.println("\n--- View Student's Courses ---");
        Long studentId = getLongInput("Enter student ID: ");
        
        Student student = studentDAO.getStudentById(studentId);
        if (student == null) {
            System.out.println("Student with ID " + studentId + " not found.");
            return;
        }
        
        List<Course> courses = courseDAO.getCoursesForStudent(studentId);
        System.out.println("Courses for student " + student.getName() + ":");
        
        if (courses == null || courses.isEmpty()) {
            System.out.println("No courses found for this student.");
        } else {
            for (Course course : courses) {
                System.out.println("  " + course);
            }
        }
    }
    
    private static void viewCourseStudents() {
        System.out.println("\n--- View Course's Students ---");
        Long courseId = getLongInput("Enter course ID: ");
        
        Course course = courseDAO.getCourseById(courseId);
        if (course == null) {
            System.out.println("Course with ID " + courseId + " not found.");
            return;
        }
        
        List<Student> students = studentDAO.getStudentsInCourse(courseId);
        System.out.println("Students enrolled in course " + course.getTitle() + ":");
        
        if (students == null || students.isEmpty()) {
            System.out.println("No students found for this course.");
        } else {
            for (Student student : students) {
                System.out.println("  " + student);
            }
        }
    }
    
    private static void displayAllData() {
        System.out.println("\n=== ALL SYSTEM DATA ===");
        
        System.out.println("\n--- Students ---");
        viewAllStudents();
        
        System.out.println("\n--- Courses ---");
        viewAllCourses();
        
        System.out.println("\n======================");
    }
    
    private static void displayStatistics() {
        System.out.println("\n=== SYSTEM STATISTICS ===");
        
        Long studentCount = studentDAO.getStudentCount();
        Long courseCount = courseDAO.getCourseCount();
        Long addressCount = addressDAO.getAddressCount();
        
        System.out.println("Total Students: " + studentCount);
        System.out.println("Total Courses: " + courseCount);
        System.out.println("Total Addresses: " + addressCount);
        
        List<Course> coursesWithNoStudents = courseDAO.getCoursesWithNoStudents();
        System.out.println("Courses with no students: " + (coursesWithNoStudents != null ? coursesWithNoStudents.size() : 0));
        
        System.out.println("=========================");
    }
    
    // Utility Methods
    
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
    
    private static Long getLongInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Long.parseLong(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}

