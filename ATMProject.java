import java.util.Scanner;

class BankDetails {

    private double currentBalance;

    BankDetails(double startingMoney) {

        currentBalance = startingMoney;
    }

    void depositMoney(double amount) {

        if (amount > 0) {

            currentBalance += amount;

            System.out.println("Amount deposited successfully.");
        } 
        else {

            System.out.println("Invalid amount.");
        }
    }

    void withdrawMoney(double amount) {

        if (amount <= 0) {

            System.out.println("Enter valid amount.");
        } 
        else if (amount > currentBalance) {

            System.out.println("Insufficient balance.");
        } 
        else {

            currentBalance -= amount;

            System.out.println("Please collect your cash.");
        }
    }

    void showBalance() {

        System.out.println("Available Balance: ₹" + currentBalance);
    }
}

public class ATMProject {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        BankDetails userAccount = new BankDetails(5000);

        int choice;

        do {

            System.out.println("\n====== ATM MENU ======");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:

                    userAccount.showBalance();
                    break;

                case 2:

                    System.out.print("Enter amount to deposit: ");
                    double deposit = input.nextDouble();

                    userAccount.depositMoney(deposit);
                    break;

                case 3:

                    System.out.print("Enter amount to withdraw: ");
                    double withdraw = input.nextDouble();

                    userAccount.withdrawMoney(withdraw);
                    break;

                case 4:

                    System.out.println("Thank you for using ATM.");
                    break;

                default:

                    System.out.println("Invalid option.");
            }

        } while (choice != 4);

        input.close();
    }
}