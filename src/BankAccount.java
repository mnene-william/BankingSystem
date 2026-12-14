
import java.util.ArrayList;
import java.util.List;

public abstract class BankAccount {
    

    private String accountNumber;
    private String accountHolder;
    private double balance;


    private List<Transaction> transactionHistory;

    public BankAccount(String accountNumber, String accountHolder, double initialBalance){

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;

        this.transactionHistory = new ArrayList<>();

        if (initialBalance > 0) {
    transactionHistory.add(
        new Transaction("DEPOSIT", initialBalance, balance,
                        true, "Opening balance")
    );
}

       
    }

    public void deposit(double amount){

        if (amount <=0) {

            throw new IllegalArgumentException("Deposit Amount must be greater than zero.");
        }

        validateDeposit(amount);
        balance +=amount;

        transactionHistory.add(new Transaction("DEPOSIT", amount, balance, true, "Deposit successful"));

        System.out.println("Deposit successful: Ksh " + amount);


    }

    protected void validateDeposit(double amount){

    }

    public abstract boolean withdraw(double amount);

    public abstract double calculateInterest();

    public void addInterest() {
    double interest = calculateInterest();

    if (interest > 0) {
        balance += interest;

        transactionHistory.add(
            new Transaction("INTEREST", interest, balance,
                            true, "Interest added")
        );

        System.out.println("Interest added: KSh " + interest);
    }
  }

    protected void deductBalance(double amount){

        balance -=amount;
    }

    protected void recordTransaction(String type, double amount) {
        
        transactionHistory.add(new Transaction(type, amount, balance, true, "Transaction successful")
    );
    }

    protected void recordFailedTransaction(String type, double amount, String note) {
    transactionHistory.add(
        new Transaction(type, amount, balance, false, note)
    );
}

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    public void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: KSh " + balance);
    }
}

