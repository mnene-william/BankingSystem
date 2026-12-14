
import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    

    private String accountNumber;
    private String accountHolder;
    private double balance;


    private List<Transaction> transactionHistory;

    public BankAccount(String accountNumber, String accountHolder, double initialBalance){

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;

        this.transactionHistory = new ArrayList<>();

       
    }

    public void deposit(double amount){

        if (amount <=0) {

            throw new IllegalArgumentException("Deposit Amount must be greater than zero.");
        }

        validateDeposit(amount);
        balance +=amount;

        transactionHistory.add(new Transaction("DEPOSIT", amount));

        System.out.println("Deposit successful: Ksh " + amount);


    }

    protected void validateDeposit(double amount){

    }

    public abstract boolean withdraw(double amount);

    public abstract double calculateInterest();

    protected void deductBalance(double amount){

        balance -=amount;
    }

    protected void recordTransaction(String tyoe, double amount){

        transactionHistory.add(new Transaction(type, double amount))


    }
}
