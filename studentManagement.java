
import java.util.Scanner;

public class StudentManagement {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("Student Management System");
            System.out.println("1. Exit");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {

                System.out.println("Goodbye!");
                break;
            }
        }

        sc.close();
    }
}
