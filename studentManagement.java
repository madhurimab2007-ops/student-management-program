
import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> students = new ArrayList<>();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter Student Name: ");
                String name = sc.nextLine();

                students.add(name);

                System.out.println("Student added successfully!");

            } 
            else if (choice == 2) {

                System.out.println("\nStudent List:");

                if (students.isEmpty()) {
                    System.out.println("No students found!");
                } 
                else {
                    for (String student : students) {
                        System.out.println(student);
                    }
                }

            } 
            else if (choice == 3) {

                System.out.println("Goodbye!");
                break;

            } 
            else {

                System.out.println("Invalid choice!");

            }
        }

        sc.close();
    }
}
