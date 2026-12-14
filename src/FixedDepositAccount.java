
import java.time.LocalDate;

public class FixedDepositAccount extends BankAccount {

    private static final double INTEREST_RATE = 0.08;
    private LocalDate maturityDate;

    public FixedDepositAccount(String accountNumber, String accountHolder,
                               double initialBalance, int termMonths) {

        super(accountNumber, accountHolder, initialBalance);
        this.maturityDate = LocalDate.now().plusMonths(termMonths);
    }

    @Override
    public boolean withdraw(double amount) {

        try {
            if (amount <= 0) {
                throw new InvalidTransactionException(
                    "Withdrawal amount must be greater than zero."
                );
            }

            if (LocalDate.now().isBefore(maturityDate)) {
                throw new InvalidTransactionException(
                    "Fixed deposit has not matured."
                );
            }

            if (amount > getBalance()) {
                throw new InsufficientFundsException(
                    "Insufficient balance."
                );
            }

            deductBalance(amount);
            recordTransaction("WITHDRAWAL", amount);

            System.out.println("Fixed deposit withdrawal successful: KSh " + amount);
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

    public LocalDate getMaturityDate() {
        return maturityDate;
    }
}
