package studentrecordsystems;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        int choice;

        do {
            System.out.println("\n==== Student Record Systems ====");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Sort Students by Name");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    String id = sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Grade: ");
                    double grade = sc.nextDouble();

                    Student student = new Student(id, name, course, grade);
                    manager.addStudent(student);
                    break;

                case 2:
                    System.out.print("Enter Student ID to search: ");
                    id = sc.nextLine();
                    manager.searchStudent(id);
                    break;

                case 3:
                    System.out.print("Enter Student ID to delete: ");
                    id = sc.nextLine();
                    manager.deleteStudent(id);
                    break;

                case 4:
                    manager.displayAllStudents();
                    break;

                case 5:
                    manager.sortByName();
                    manager.displayAllStudents();
                    break;

                case 0:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}
