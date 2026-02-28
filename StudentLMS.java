import java.util.Random;
import java.util.Scanner;

public class StudentLMS {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String registeredName = null;
        String registeredPassword = null;
        boolean studyMaterialOpened = false;
        int marks = 0;
        boolean loggedIn = false;

        while (true) {
            System.out.println("\nChoose an option: registration, login, study, marks, exit");
            System.out.print("Your choice: ");
            String choice = scanner.nextLine().toLowerCase();

            switch (choice) {
                case "registration":
                    System.out.print("Enter student name: ");
                    registeredName = scanner.nextLine();
                    System.out.print("Create password: ");
                    registeredPassword = scanner.nextLine();
                    loggedIn = false;
                    System.out.println("Registration completed.");
                    break;
                case "login":
                    if (registeredName == null) {
                        System.out.println("No registration found. Please register first.");
                        break;
                    }
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter password: ");
                    String password = scanner.nextLine();
                    if (registeredName.equals(name) && registeredPassword.equals(password)) {
                        loggedIn = true;
                        System.out.println("Login successful.");
                        marks = random.nextInt(500);
                    } else {
                        loggedIn = false;
                        System.out.println("Invalid credentials.");
                    }
                    break;
                case "study":
                    if (!loggedIn) {
                        System.out.println("Please login to open study material.");
                        break;
                    }
                    studyMaterialOpened = true;
                    System.out.println("Study material opened.");
                    break;
                case "marks":
                    if (!loggedIn) {
                        System.out.println("Please login to view marks.");
                        break;
                    }
                    System.out.println("Total marks (out of 500): " + marks);
                    break;
                case "exit":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Unknown option.");
                    break;
            }
        }
    }
}
