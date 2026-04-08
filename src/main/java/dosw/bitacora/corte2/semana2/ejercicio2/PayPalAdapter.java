package dosw.bitacora.corte2.semana2.ejercicio2;

// Adapter: adapta la API de PayPal a la interfaz interna PaymentProcessor
public class PayPalAdapter implements PaymentProcessor {

    private final ExternalPayPalAPI payPal;

    public PayPalAdapter(ExternalPayPalAPI payPal) {
        this.payPal = payPal;
    }

    @Override
    public void processPayment(String recipient, double amount) {
        payPal.makePayment(recipient, amount);
    }
}
