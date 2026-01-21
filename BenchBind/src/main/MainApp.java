package main;

import java.util.Scanner;

import databaseoperation.AdminOperation;
import databaseoperation.StudentOperation;
import model.Student;
import services.SeatAllocator;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            AdminOperation adminOp = new AdminOperation();

            System.out.println("===== ADMIN LOGIN =====");
            System.out.print("Username: ");
            String user = sc.nextLine();
            System.out.print("Password: ");
            String pass = sc.nextLine();

            if (!adminOp.login(user, pass)) {
                System.out.println("❌ Invalid Credentials\n");
                continue;
            }

            System.out.println("✅ Login Successful");

            StudentOperation stuOp = new StudentOperation();
            boolean loggedIn = true;

            while (loggedIn) {

                System.out.println("\n1. Allocate Seat");
                System.out.println("2. View Seating");
                System.out.println("3. Update Seat");
                System.out.println("4. Delete Student");
                System.out.println("5. Reset Data");
                System.out.println("6. Logout");
                System.out.print("Enter choice: ");

                int ch = sc.nextInt();

                switch (ch) {

                    case 1:
                        sc.nextLine();
                        System.out.print("Roll No: ");
                        String roll = sc.nextLine();
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Subject Code: ");
                        String sub = sc.nextLine();

                        int[] seat = SeatAllocator.allocateSeat(sub);
                        stuOp.addStudent(new Student(roll, name, sub, seat[0], seat[1]));
                        break;

                    case 2:
                        stuOp.viewStudents();
                        break;

                    case 3:
                        sc.nextLine();
                        System.out.print("Roll No: ");
                        roll = sc.nextLine();
                        System.out.print("New Hall No: ");
                        int h = sc.nextInt();
                        System.out.print("New Seat No: ");
                        int s = sc.nextInt();
                        stuOp.updateSeat(roll, h, s);
                        break;

                    case 4:
                        sc.nextLine();
                        System.out.print("Roll No: ");
                        stuOp.deleteStudent(sc.nextLine());
                        break;

                    case 5:
                        stuOp.resetAll();
                        break;

                    case 6:
                        sc.nextLine();
                        System.out.print("Do you want to login again? (yes/no): ");
                        String choice = sc.nextLine();

                        if (choice.equalsIgnoreCase("yes")) {
                            loggedIn = false;
                        } else {
                            System.out.println("👋 Goodbye!");
                            sc.close();
                            System.exit(0);
                        }
                        break;

                    default:
                        System.out.println("❌ Invalid Choice");
                }
            }
        }
    }
}
