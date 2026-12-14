import java.util.ArrayList;
import java.util.List;

public class Bank {

    private List<BankAccount> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

        public void registerAccount(BankAccount account) {

        if (searchAccount(account.getAccountNumber()) != null) {
            System.out.println("Account number already exists.");
            return;
        }

        accounts.add(account);
        System.out.println("Account registered successfully.");
    }

        public BankAccount searchAccount(String accountNumber) {

        for (BankAccount account : accounts) {

            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }

        return null;
    }

        // Display all registered accounts
    public void displayAllAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts registered.");
            return;
        }

        for (BankAccount account : accounts) {
            account.displayAccountInfo();
            System.out.println("----------------------");
        }
    }

}