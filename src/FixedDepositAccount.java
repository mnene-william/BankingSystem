import java.time.LocalDate;

public class FixedDepositAccount {

    private static final double INTEREST_RATE = 0.08;
    private LocalDate maturityDate;

    public FixedDepositAccount(String accountNumber, String accountHolder, double initialBalance, int termMonths) {
                                
                                
        super(accountNumber, accountHolder, initialBalance);

        this.maturityDate = LocalDate.now().plusMonths(termMonths);

    
    }

    @Override
    public boolean withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return false;
        }

        if (LocalDate.now().isBefore(maturityDate)) {
            System.out.println("Withdrawal denied. Fixed deposit has not matured.");
            return false;
        }

        if (amount > getBalance()) {
            System.out.println("Insufficient balance.");
            return false;
        }

        deductBalance(amount);

        recordTransaction("WITHDRAWAL", amount);

        System.out.println("Fixed deposit withdrawal successful: KSh " + amount);

        return true;

         @Override
    public double calculateInterest() {
        return getBalance() * INTEREST_RATE;
    }

    public LocalDate getMaturityDate() {
        return maturityDate;
    }
}
}