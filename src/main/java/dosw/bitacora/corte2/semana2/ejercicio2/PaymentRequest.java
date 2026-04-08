package dosw.bitacora.corte2.semana2.ejercicio2;

public class PaymentRequest {

    private final String recipient;
    private final double amount;
    private final double accountBalance;

    public PaymentRequest(String recipient, double amount, double accountBalance) {
        this.recipient = recipient;
        this.amount = amount;
        this.accountBalance = accountBalance;
    }

    public String getRecipient() { return recipient; }
    public double getAmount() { return amount; }
    public double getAccountBalance() { return accountBalance; }
}
