import java.util.ArrayList;
import java.util.Scanner;

public class SchoolManagementSystem {

    // Student class
    static class Student {
        int id;
        String name;
        int grade;

        Student(int id, String name, int grade) {
            this.id = id;
            this.name = name;
            this.grade = grade;
        }

        void display() {
            System.out.println("ID: " + id + ", Name: " + name + ", Grade: " + grade);
        }
    }

    // Teacher class
    static class Teacher {
        int id;
        String name;
        String subject;

        Teacher(int id, String name, String subject) {
            this.id = id;
            this.name = name;
            this.subject = subject;
        }

        void display() {
            System.out.println("ID: " + id + ", Name: " + name + ", Subject: " + subject);
        }
    }

    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<Teacher> teachers = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== School Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Teacher");
            System.out.println("4. View Teachers");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent(sc);
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    addTeacher(sc);
                    break;
                case 4:
                    viewTeachers();
                    break;
                case 5:
                    System.out.println("Exiting system...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }

    static void addStudent(Scanner sc) {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Grade: ");
        int grade = sc.nextInt();

        students.add(new Student(id, name, grade));
        System.out.println("Student added successfully!");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n--- Student List ---");
        for (Student s : students) {
            s.display();
        }
    }

    static void addTeacher(Scanner sc) {
        System.out.print("Enter Teacher ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Teacher Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Subject: ");
        String subject = sc.nextLine();

        teachers.add(new Teacher(id, name, subject));
        System.out.println("Teacher added successfully!");
    }

    static void viewTeachers() {
        if (teachers.isEmpty()) {
            System.out.println("No teachers found.");
            return;
        }
        System.out.println("\n--- Teacher List ---");
        for (Teacher t : teachers) {
            t.display();
        }
    }
}
