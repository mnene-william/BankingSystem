
public class CurrentAccount extends BankAccount {

    private static final double OVERDRAFT_LIMIT = 10000;

    public CurrentAccount(String accountNumber, String accountHolder, double initialBalance) {
        super(accountNumber, accountHolder, initialBalance);
    }

    @Override
    public boolean withdraw(double amount) {

        try {
            if (amount <= 0) {
                throw new InvalidTransactionException(
                    "Withdrawal amount must be greater than zero."
                );
            }

            if (getBalance() - amount < -OVERDRAFT_LIMIT) {
                throw new InsufficientFundsException(
                    "Overdraft limit of KSh 10,000 exceeded."
                );
            }

            deductBalance(amount);
            recordTransaction("WITHDRAWAL", amount);

            System.out.println("Current account withdrawal successful: KSh " + amount);
            return true;

        } catch (InvalidTransactionException e) {
            recordFailedTransaction("WITHDRAWAL", amount, e.getMessage());
            System.out.println("Withdrawal denied: " + e.getMessage());
            return false;
        }
    }

    @Override
    public double calculateInterest() {
        return 0;
    }
}


