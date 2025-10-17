import java.util.ArrayList;
import java.util.Scanner;

// Class representing a student
class Student {
    private int rollNumber;
    private String name;
    private int age;
    private String course;

    // Constructor
    public Student(int rollNumber, String name, int age, String course) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // Getters and Setters
    public int getRollNumber() {
        return rollNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    // Display student details
    public void display() {
        System.out.println("Roll No: " + rollNumber + " | Name: " + name + " | Age: " + age + " | Course: " + course);
    }
}

// Main class for Student Management
public class StudentManagementSystem {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    // Main menu
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n🎓 STUDENT MANAGEMENT SYSTEM 🎓");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> System.out.println("👋 Exiting... Thank you!");
                default -> System.out.println("⚠️ Invalid choice! Try again.");
            }
        } while (choice != 6);
    }

    // 1️⃣ Add new student
    private static void addStudent() {
        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        students.add(new Student(roll, name, age, course));
        System.out.println("✅ Student added successfully!");
    }

    // 2️⃣ View all students
    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("⚠️ No student records found!");
            return;
        }

        System.out.println("\n--- Student List ---");
        for (Student s : students) {
            s.display();
        }
    }

    // 3️⃣ Search student by roll number
    private static void searchStudent() {
        System.out.print("Enter Roll Number to search: ");
        int roll = sc.nextInt();

        for (Student s : students) {
            if (s.getRollNumber() == roll) {
                System.out.println("✅ Student Found:");
                s.display();
                return;
            }
        }
        System.out.println("❌ Student not found!");
    }

    // 4️⃣ Update student details
    private static void updateStudent() {
        System.out.print("Enter Roll Number to update: ");
        int roll = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.getRollNumber() == roll) {
                System.out.print("Enter new name: ");
                s.setName(sc.nextLine());
                System.out.print("Enter new age: ");
                s.setAge(sc.nextInt());
                sc.nextLine();
                System.out.print("Enter new course: ");
                s.setCourse(sc.nextLine());

                System.out.println("✅ Student updated successfully!");
                return;
            }
        }
        System.out.println("❌ Student not found!");
    }

    // 5️⃣ Delete student record
    private static void deleteStudent() {
        System.out.print("Enter Roll Number to delete: ");
        int roll = sc.nextInt();

        for (Student s : students) {
            if (s.getRollNumber() == roll) {
                students.remove(s);
                System.out.println("🗑️ Student deleted successfully!");
                return;
            }
        }
        System.out.println("❌ Student not found!");
    }
}
