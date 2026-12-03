import java.util.Scanner;

public class Atm {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int balance = 1000;
        int choice;

        do {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter deposit amount: ");
                    int deposit = input.nextInt();

                    if (deposit > 0) {
                        balance = balance + deposit;
                        System.out.println("Deposit successful!");
                    } else {
                        System.out.println("Invalid deposit amount.");
                    }
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    int withdrawal = input.nextInt();

                    if (withdrawal <= 0) {
                        System.out.println("Invalid withdrawal amount.");
                    }
                    else if (withdrawal > balance) {
                        System.out.println("Insufficient balance.");
                    }
                    else {
                        balance = balance - withdrawal;
                        System.out.println("Withdrawal successful!");
                    }
                    break;

                case 3:
                    System.out.println("Your balance is: " + balance);
                    break;

                case 4:
                    System.out.println("Thank you for using our ATM.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

  
    }
}
