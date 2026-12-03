import java.util.Scanner;

public class ATMSimulator {

    public static void main(String[] args) {

        Scanner inputCollector = new Scanner(System.in);

        int balance = 1000;
        int choice;
        int amount;

        do {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("\nEnter your choice: ");
            choice = inputCollector.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter amount to deposit: ");
                    amount = inputCollector.nextInt();

                    if (amount > 0) {
                        balance = balance + amount;
                        System.out.println("Deposit successful!");
                        System.out.println("New Balance: " + balance);
                    } else {
                        System.out.println("Invalid deposit amount!");
                    }
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    amount = inputCollector.nextInt();

                    if (amount <= 0) {
                        System.out.println("Invalid withdrawal amount!");
                    }
                    else if (amount > balance) {
                        System.out.println("Insufficient funds!");
                    }
                    else {
                        balance = balance - amount;
                        System.out.println("Withdrawal successful!");
                        System.out.println("Remaining Balance: " + balance);
                    }
                    break;

                case 3:
                    System.out.println("Your Current Balance is: " + balance);
                    break;

                case 4:
                    System.out.println("Thank you for using our ATM!");
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1-4.");
            }

        } while (choice != 4);


    }
}
