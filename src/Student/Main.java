package Student;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO(); // DAO instance
        int choice;

        do {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1 -> {
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Course: ");
                    String course = sc.nextLine();

                    Student s = new Student(name, age, email, course);
                    if (dao.addStudent(s)) System.out.println("Student added!");
                    else System.out.println("Failed to add student.");
                }
                case 2 -> {
                    List<Student> students = dao.getAllStudents();
                    if (students.isEmpty()) System.out.println("No students found.");
                    else students.forEach(System.out::println);
                }
                case 3 -> {
                    System.out.print("Enter student ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Name: ");
                    String name = sc.nextLine();
                    System.out.print("New Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Email: ");
                    String email = sc.nextLine();
                    System.out.print("New Course: ");
                    String course = sc.nextLine();

                    Student s = new Student(name, age, email, course);
                    if (dao.updateStudent(id, s)) System.out.println("Student updated!");
                    else System.out.println("Update failed or ID not found.");
                }
                case 4 -> {
                    System.out.print("Enter student ID to delete: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    if (dao.deleteStudent(id)) System.out.println("Student deleted!");
                    else System.out.println("Delete failed or ID not found.");
                }
                case 5 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}

