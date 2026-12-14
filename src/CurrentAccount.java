public class CurrentAccount extends BankAccount {

    private static final double OVERDRAFT_LIMIT = 10000;

    public CurrentAccount(String accountNumber, String accountHolder, double initialBalance) {
        
        super(accountNumber, accountHolder, initialBalance);
    }

