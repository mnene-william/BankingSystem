
import java.time.LocalDateTime;

public class Transaction {

    private static int counter = 1000;

    private final String id = "TXN" + (++counter);
    private final String type;
    private final double amount;
    private final double balanceAfter;
    private final boolean successful;
    private final String note;
    private final LocalDateTime time = LocalDateTime.now().withNano(0);

    public Transaction(String type, double amount, double balanceAfter,
                       boolean successful, String note) {

        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.successful = successful;
        this.note = note;
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }

    public boolean isSuccessful() {
        return successful;
    }

    public String getNote() {
        return note;
    }

    @Override
    public String toString() {
        return String.format(
            "%s | %s | %-10s | %9.2f | balance %9.2f | %s | %s",
            id, time, type, amount, balanceAfter,
            successful ? "SUCCESS" : "FAILED", note
        );
    }

    public void displayTransaction() {
        System.out.println(toString());
    }
}

