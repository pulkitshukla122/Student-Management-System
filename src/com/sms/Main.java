package com.sms;

import com.sms.dao.CourseDAO;
import com.sms.dao.EnrollmentDAO;
import com.sms.dao.StudentDAO;
import com.sms.model.Course;
import com.sms.model.Enrollment;
import com.sms.model.Student;
import com.sms.util.GpaCalculator;

import java.util.List;
import java.util.Scanner;

/**
 * Console entry point for the Student Management System.
 * Wires together the DAOs and presents a simple text menu.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();
    private static final CourseDAO courseDAO = new CourseDAO();
    private static final EnrollmentDAO enrollmentDAO = new EnrollmentDAO();
    private static final GpaCalculator gpaCalculator = new GpaCalculator();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMainMenu();
            switch (readInt("Choose an option: ")) {
                case 1: studentMenu(); break;
                case 2: courseMenu(); break;
                case 3: enrollmentMenu(); break;
                case 0: running = false; break;
                default: System.out.println("Invalid option.");
            }
        }
        System.out.println("Goodbye!");
        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("1. Manage Students");
        System.out.println("2. Manage Courses");
        System.out.println("3. Manage Enrollments & Grades");
        System.out.println("0. Exit");
    }

    // ---------------- STUDENTS ----------------

    private static void studentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- Students --");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. View Student by ID (+ transcript)");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("0. Back");

            switch (readInt("Choose: ")) {
                case 1: addStudent(); break;
                case 2: listStudents(); break;
                case 3: viewStudentDetail(); break;
                case 4: updateStudent(); break;
                case 5: deleteStudent(); break;
                case 0: back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private static void addStudent() {
        String name = readString("Name: ");
        String email = readString("Email: ");
        String phone = readString("Phone: ");
        String major = readString("Major: ");
        int year = readInt("Enrollment year: ");

        Student s = new Student(name, email, phone, major, year);
        studentDAO.create(s);
        System.out.println("Created: " + s.getDetails());
    }

    private static void listStudents() {
        List<Student> students = studentDAO.getAll();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : students) {
            System.out.println(s.getDetails()); // polymorphic call
        }
    }

    private static void viewStudentDetail() {
        int id = readInt("Student ID: ");
        Student s = studentDAO.getById(id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println(s.getDetails());
        System.out.println("Transcript:");
        List<String> transcript = enrollmentDAO.getTranscript(id);
        if (transcript.isEmpty()) {
            System.out.println("  (no enrollments yet)");
        } else {
            transcript.forEach(line -> System.out.println("  " + line));
        }
    }

    private static void updateStudent() {
        int id = readInt("Student ID to update: ");
        Student s = studentDAO.getById(id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("Leave blank to keep current value.");

        String name = readString("Name [" + s.getName() + "]: ");
        if (!name.isBlank()) s.setName(name);

        String email = readString("Email [" + s.getEmail() + "]: ");
        if (!email.isBlank()) s.setEmail(email);

        String phone = readString("Phone [" + s.getPhone() + "]: ");
        if (!phone.isBlank()) s.setPhone(phone);

        String major = readString("Major [" + s.getMajor() + "]: ");
        if (!major.isBlank()) s.setMajor(major);

        boolean ok = studentDAO.update(s);
        System.out.println(ok ? "Updated." : "Update failed.");
    }

    private static void deleteStudent() {
        int id = readInt("Student ID to delete: ");
        boolean ok = studentDAO.delete(id);
        System.out.println(ok ? "Deleted." : "Delete failed (check ID).");
    }

    // ---------------- COURSES ----------------

    private static void courseMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- Courses --");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Update Course");
            System.out.println("4. Delete Course");
            System.out.println("0. Back");

            switch (readInt("Choose: ")) {
                case 1: addCourse(); break;
                case 2: listCourses(); break;
                case 3: updateCourse(); break;
                case 4: deleteCourse(); break;
                case 0: back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private static void addCourse() {
        String code = readString("Course code (e.g. CS101): ");
        String name = readString("Course name: ");
        int credits = readInt("Credits: ");
        String instructor = readString("Instructor name: ");

        Course c = new Course(code, name, credits, instructor);
        courseDAO.create(c);
        System.out.println("Created: " + c);
    }

    private static void listCourses() {
        List<Course> courses = courseDAO.getAll();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        courses.forEach(System.out::println);
    }

    private static void updateCourse() {
        int id = readInt("Course ID to update: ");
        Course c = courseDAO.getById(id);
        if (c == null) {
            System.out.println("Course not found.");
            return;
        }
        System.out.println("Leave blank to keep current value.");

        String name = readString("Name [" + c.getCourseName() + "]: ");
        if (!name.isBlank()) c.setCourseName(name);

        String instructor = readString("Instructor [" + c.getInstructorName() + "]: ");
        if (!instructor.isBlank()) c.setInstructorName(instructor);

        boolean ok = courseDAO.update(c);
        System.out.println(ok ? "Updated." : "Update failed.");
    }

    private static void deleteCourse() {
        int id = readInt("Course ID to delete: ");
        boolean ok = courseDAO.delete(id);
        System.out.println(ok ? "Deleted." : "Delete failed (check ID).");
    }

    // ---------------- ENROLLMENTS / GRADES ----------------

    private static void enrollmentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- Enrollments & Grades --");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. Assign / Update Grade");
            System.out.println("3. View All Enrollments");
            System.out.println("4. Recalculate Student GPA");
            System.out.println("0. Back");

            switch (readInt("Choose: ")) {
                case 1: enrollStudent(); break;
                case 2: assignGrade(); break;
                case 3: listEnrollments(); break;
                case 4: recalcGpa(); break;
                case 0: back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private static void enrollStudent() {
        int studentId = readInt("Student ID: ");
        int courseId = readInt("Course ID: ");
        String semester = readString("Semester (e.g. Fall2026): ");

        if (studentDAO.getById(studentId) == null) {
            System.out.println("No such student.");
            return;
        }
        if (courseDAO.getById(courseId) == null) {
            System.out.println("No such course.");
            return;
        }

        Enrollment e = new Enrollment(studentId, courseId, semester);
        enrollmentDAO.create(e);
        System.out.println("Enrolled: " + e);
    }

    private static void assignGrade() {
        int enrollmentId = readInt("Enrollment ID: ");
        String grade = readString("Letter grade (A, A-, B+, B, B-, C+, C, C-, D, F): ");
        boolean ok = enrollmentDAO.assignGrade(enrollmentId, grade);
        System.out.println(ok ? "Grade assigned." : "Failed (check enrollment ID).");
    }

    private static void listEnrollments() {
        List<Enrollment> all = enrollmentDAO.getAll();
        if (all.isEmpty()) {
            System.out.println("No enrollments found.");
            return;
        }
        all.forEach(System.out::println);
    }

    private static void recalcGpa() {
        int studentId = readInt("Student ID: ");
        Student s = studentDAO.getById(studentId);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        double gpa = gpaCalculator.calculate(studentId);
        studentDAO.updateGpa(studentId, gpa);
        System.out.printf("New GPA for %s: %.2f%n", s.getName(), gpa);
    }

    // ---------------- INPUT HELPERS ----------------

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline
        return value;
    }
}
