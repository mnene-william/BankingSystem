import java.time.LocalDate;

public class FixedDepositAccount {

    private static final double INTEREST_RATE = 0.08;
    private LocalDate maturityDate;

    public FixedDepositAccount(String accountNumber, String accountHolder, double initialBalance, int termMonths) {
                                
                                
                                super(accountNumber, accountHolder, initialBalance);

        this.maturityDate = LocalDate.now().plusMonths(termMonths);
    
}
