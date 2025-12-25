import java.io.*;
import java.util.*;

public class StudentManagementSystem {

    private static final String FILE_NAME = "students.dat";
    private static List<Student> students = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadData();
        int choice;

        do {
            showMenu();
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> editStudent();
                case 3 -> searchStudent();
                case 4 -> displayStudents();
                case 5 -> saveAndExit();
                default -> System.out.println("❌ Invalid choice! Try again.");
            }
        } while (choice != 5);
    }

    // ---------- MENU ----------
    private static void showMenu() {
        System.out.println("\n==============================================");
        System.out.println("        🎓 STUDENT MANAGEMENT SYSTEM 🎓");
        System.out.println("==============================================");
        System.out.println("1. Add Student");
        System.out.println("2. Edit Student");
        System.out.println("3. Search Student");
        System.out.println("4. Display All Students");
        System.out.println("5. Exit");
        System.out.println("==============================================");
    }

    // ---------- ADD ----------
    private static void addStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.getRollNo() == roll) {
                System.out.println("❌ Roll number already exists!");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Grade: ");
        String grade = sc.nextLine();

        if (name.isEmpty() || grade.isEmpty()) {
            System.out.println("❌ Fields cannot be empty!");
            return;
        }

        students.add(new Student(roll, name, age, grade));
        System.out.println("✅ Student added successfully!");
    }

    // ---------- EDIT ----------
    private static void editStudent() {
        System.out.print("Enter Roll No to Edit: ");
        int roll = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.getRollNo() == roll) {
                System.out.print("Enter New Name: ");
                s.setName(sc.nextLine());

                System.out.print("Enter New Age: ");
                s.setAge(sc.nextInt());
                sc.nextLine();

                System.out.print("Enter New Grade: ");
                s.setGrade(sc.nextLine());

                System.out.println("✅ Student details updated!");
                return;
            }
        }
        System.out.println("❌ Student not found!");
    }

    // ---------- SEARCH ----------
    private static void searchStudent() {
        System.out.print("Enter Roll No to Search: ");
        int roll = sc.nextInt();

        for (Student s : students) {
            if (s.getRollNo() == roll) {
                printHeader();
                System.out.println(s);
                printFooter();
                return;
            }
        }
        System.out.println("❌ Student not found!");
    }

    // ---------- DISPLAY ----------
    private static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("⚠ No student records found.");
            return;
        }

        printHeader();
        for (Student s : students) {
            System.out.println(s);
        }
        printFooter();
    }

    // ---------- TABLE DESIGN ----------
    private static void printHeader() {
        System.out.println("------------------------------------------------");
        System.out.println("| Roll   | Name            | Age  | Grade |");
        System.out.println("------------------------------------------------");
    }

    private static void printFooter() {
        System.out.println("------------------------------------------------");
    }

    // ---------- FILE HANDLING ----------
    private static void saveAndExit() {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(students);
            System.out.println("💾 Data saved successfully!");
            System.out.println("👋 Exiting Student Management System...");
        } catch (IOException e) {
            System.out.println("❌ Error saving data!");
        }
    }

    private static void loadData() {
        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            students = (List<Student>) in.readObject();
        } catch (Exception e) {
            students = new ArrayList<>();
        }
    }
}
