
public class SavingsAccount extends BankAccount {

    private static final double INTEREST_RATE = 0.04;
    private static final double MINIMUM_BALANCE = 500;

    public SavingsAccount(String accountNumber, String accountHolder, double initialBalance) {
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

            if (getBalance() - amount < MINIMUM_BALANCE) {
                throw new InsufficientFundsException(
                    "Minimum balance of KSh 500 must be maintained."
                );
            }

            deductBalance(amount);
            recordTransaction("WITHDRAWAL", amount);

            System.out.println("Savings withdrawal successful: KSh " + amount);
            return true;

        } catch (InvalidTransactionException e) {
            recordFailedTransaction("WITHDRAWAL", amount, e.getMessage());
            System.out.println("Withdrawal denied: " + e.getMessage());
            return false;
        }
    }

    @Override
    public double calculateInterest() {
        return getBalance() * INTEREST_RATE;
    }
}

