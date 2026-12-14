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

     public void displayTransactionHistory(String accountNumber) {

        BankAccount account = searchAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.println("Transaction History for " + accountNumber);

        if (account.getTransactionHistory().isEmpty()) {
            System.out.println("No transactions recorded.");
            return;
        }

        for (Transaction transaction : account.getTransactionHistory()) {
            transaction.displayTransaction();
        }
    }

 
    public int getAccountCount() {
        return accounts.size();
    }
}

