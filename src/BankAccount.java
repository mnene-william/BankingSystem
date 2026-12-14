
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
}
