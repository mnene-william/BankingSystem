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
    
}
