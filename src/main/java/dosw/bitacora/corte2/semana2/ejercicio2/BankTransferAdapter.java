package dosw.bitacora.corte2.semana2.ejercicio2;

// Adapter: adapta la API bancaria (requiere routing) a la interfaz interna
public class BankTransferAdapter implements PaymentProcessor {

    private final ExternalBankTransferAPI bankTransfer;
    private final String routing;

    public BankTransferAdapter(ExternalBankTransferAPI bankTransfer, String routing) {
        this.bankTransfer = bankTransfer;
        this.routing = routing;
    }

    @Override
    public void processPayment(String recipient, double amount) {
        bankTransfer.transfer(recipient, routing, amount);
    }
}
