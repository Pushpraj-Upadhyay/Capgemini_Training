import java.util.Scanner;

public class OnlineLearningPlatform {

    static String studentUser = "student";
    static String studentPass = "123";

    static String trainerUser = "trainer";
    static String trainerPass = "abc";

    static boolean enrolled = false;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("---- ONLINE LEARNING PLATFORM ----");
        System.out.println("1. Student Login");
        System.out.println("2. Trainer Login");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        sc.nextLine();

        if (choice == 1) {
            studentLogin(sc);
        } else if (choice == 2) {
            trainerLogin(sc);
        } else {
            System.out.println("Invalid choice!");
        }

        sc.close();
    }

    static void studentLogin(Scanner sc) {
        System.out.print("Student Username: ");
        String user = sc.nextLine();
        System.out.print("Student Password: ");
        String pass = sc.nextLine();

        if (user.equals(studentUser) && pass.equals(studentPass)) {
            System.out.println("Student Login Successful!");
            studentMenu(sc);
        } else {
            System.out.println("Wrong Username or Password!");
        }
    }

    static void studentMenu(Scanner sc) {
        System.out.println("\n1. Enroll Course");
        System.out.println("2. View Course Activity");
        System.out.println("3. Generate Certificate");
        System.out.print("Choose option: ");
        int option = sc.nextInt();

        if (option == 1) {
            enrolled = true;
            System.out.println("You are enrolled in Java Basics course.");
        } else if (option == 2) {
            System.out.println("Course Activity: Variables, Loops, If-Else");
        } else if (option == 3) {
            if (enrolled) {
                System.out.println("Certificate Generated: Java Basics");
            } else {
                System.out.println("Please enroll first!");
            }
        } else {
            System.out.println("Invalid option!");
        }
    }

    // Trainer Login
    static void trainerLogin(Scanner sc) {
        System.out.print("Trainer Username: ");
        String user = sc.nextLine();
        System.out.print("Trainer Password: ");
        String pass = sc.nextLine();

        if (user.equals(trainerUser) && pass.equals(trainerPass)) {
            System.out.println("Trainer Login Successful!");
            trainerMenu();
        } else {
            System.out.println("Wrong Username or Password!");
        }
    }

    // Trainer Menu
    static void trainerMenu() {
        System.out.println("\nTrainer Actions:");
        System.out.println("Course Created: Java Basics");
        System.out.println("Program Faculty: Mr. Rajesh Kumar");
    }
}
