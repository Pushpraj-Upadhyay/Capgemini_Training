import java.util.Scanner;

public class atm {
    private String accountNumber;
    private double balance;
    private int pin;

    public atm(String accountNumber, double initialBalance, int pin) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.pin = pin;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(int pin, double amount) {
        if (pin == this.pin && amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(int pin, double amount) {
        if (pin == this.pin && amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: " + amount);
        } else {
            System.out.println("Insufficient funds or invalid withdrawal amount.");
        }
    }

    public void changePin(int oldPin, int newPin) {
        if (this.pin == oldPin) {
            this.pin = newPin;
            System.out.println("PIN changed successfully.");
        } else {
            System.out.println("Incorrect old PIN.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Account Number:");
        String enteredAccountNumber = sc.nextLine();

        System.out.println("Enter Amount:");
        double amount = sc.nextDouble();

        System.out.println("Enter PIN:");
        int enteredPin = sc.nextInt();
        atm myAtm = new atm(enteredAccountNumber, amount, enteredPin);

        System.out
                .println("Select Operation: 1-Balance Inquiry, 2-Deposit, 3-Withdraw, 4-Quick Withdrawl, 5-Change PIN");

        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.println("Current Balance: " + myAtm.getBalance());
                break;
            case 2:
                System.out.println("Enter PIN:");
                enteredPin = sc.nextInt();
                System.out.println("Enter Deposit Amount:");
                double depositAmount = sc.nextDouble();
                myAtm.deposit(enteredPin, depositAmount);
                break;

            case 3:
                System.out.println("Enter Withdrawal Amount:");
                double withdrawAmount = sc.nextDouble();
                System.out.println("Enter PIN:");
                enteredPin = sc.nextInt();
                myAtm.withdraw(enteredPin, withdrawAmount);
                break;

            case 4:
                double quickWithdrawAmount = 1000; // Fixed amount for quick withdrawal
                System.out.println("Enter PIN:");
                enteredPin = sc.nextInt();
                myAtm.withdraw(enteredPin, quickWithdrawAmount);
                break;

            case 5:
                System.out.println("Enter Old PIN:");
                int oldPin = sc.nextInt();
                System.out.println("Enter New PIN:");
                int newPin = sc.nextInt();
                myAtm.changePin(oldPin, newPin);
                break;

            default:
                System.out.println("Invalid choice.");
                break;
        }
        sc.close();
    }
}
