import java.util.Scanner;

public class Main {
        public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank();

        int choice;

        do {
            System.out.println("\n===== ZODIACS BANKING SYSTEM =====");
            System.out.println("1. Register Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Calculate Interest");
            System.out.println("5. Search Account");
            System.out.println("6. Display All Accounts");
            System.out.println("7. View Transaction History");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("Choose account type:");
                    System.out.println("1. Savings Account");
                    System.out.println("2. Current Account");
                    System.out.println("3. Fixed Deposit Account");

                    int type = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter account number: ");
                    String number = scanner.nextLine();

                    System.out.print("Enter account holder name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter initial deposit: ");
                    double balance = scanner.nextDouble();

                    BankAccount account = null;

                    if (type == 1) {
                        account = new SavingsAccount(number, name, balance);
                    } else if (type == 2) {
                        account = new CurrentAccount(number, name, balance);
                    } else if (type == 3) {
                        System.out.print("Enter fixed deposit term in months: ");
                        int months = scanner.nextInt();

                        account = new FixedDepositAccount(
                            number, name, balance, months
                        );
                    } else {
                        System.out.println("Invalid account type.");
                    }

                    if (account != null) {
                        bank.registerAccount(account);
                    }
                    break;

                case 2:
                    System.out.print("Enter account number: ");
                    number = scanner.nextLine();

                    account = bank.searchAccount(number);

                    if (account != null) {
                        System.out.print("Enter amount to deposit: ");
                        double amount = scanner.nextDouble();
                        account.deposit(amount);
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter account number: ");
                    number = scanner.nextLine();

                    account = bank.searchAccount(number);

                    if (account != null) {
                        System.out.print("Enter amount to withdraw: ");
                        double amount = scanner.nextDouble();
                        account.withdraw(amount);
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter account number: ");
                    number = scanner.nextLine();

                    account = bank.searchAccount(number);

                    if (account != null) {
                        System.out.println(
                            "Interest: KSh " + account.calculateInterest()
                        );
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter account number: ");
                    number = scanner.nextLine();

                    account = bank.searchAccount(number);

                    if (account != null) {
                        account.displayAccountInfo();
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;

                case 6:
                    bank.displayAllAccounts();
                    break;

                case 7:
                    System.out.print("Enter account number: ");
                    number = scanner.nextLine();

                    bank.displayTransactionHistory(number);
                    break;

                case 8:
                    System.out.println("Thank you for using Zodiacs Banking System.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 8);

        scanner.close();
    }
}
    

