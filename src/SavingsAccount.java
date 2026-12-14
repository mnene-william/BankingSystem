public class SavingsAccount extends BankAccount {

    private static final double INTEREST_RATE = 0.04;
    
    private static final double MINIMUM_BALANCE = 500;

    public SavingsAccount(String accountNumber, String accountHolder, double initialBalance) {

        super(accountNumber, accountHolder, initialBalance);

    }

    @Override
    public boolean withdraw(double amount) {

        if (amount <= 0) {

            System.out.println("Invalid withdrawal amount.");

            return false;
        }

        if (getBalance() - amount < MINIMUM_BALANCE) {

            System.out.println("Withdrawal denied. Minimum balance is KSh 500.");

            return false;
        }

        deductBalance(amount);
        recordTransaction("WITHDRAWAL", amount);

        System.out.println("Savings withdrawal successful: KSh " + amount);

        return true;
    }

    @Override
    public double calculateInterest() {

        return getBalance() * INTEREST_RATE;

    }
}