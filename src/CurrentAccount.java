public class CurrentAccount extends BankAccount {

    private static final double OVERDRAFT_LIMIT = 10000;

    public CurrentAccount(String accountNumber, String accountHolder, double initialBalance) {

        super(accountNumber, accountHolder, initialBalance);
    }

      @Override
    public boolean withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return false;
        }

        if (getBalance() - amount < -OVERDRAFT_LIMIT) {
            System.out.println("Withdrawal denied. Overdraft limit exceeded.");
            return false;
        }

        deductBalance(amount);
        recordTransaction("WITHDRAWAL", amount);

        System.out.println("Current account withdrawal successful: KSh " + amount);
        return true;
    }

    @Override
    public double calculateInterest() {
        return 0;
    }
}

