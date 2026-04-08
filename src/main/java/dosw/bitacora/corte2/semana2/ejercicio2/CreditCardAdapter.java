package dosw.bitacora.corte2.semana2.ejercicio2;

// Adapter: adapta la API de tarjeta de crédito a la interfaz interna
public class CreditCardAdapter implements PaymentProcessor {

    private final ExternalCreditCardAPI creditCard;

    public CreditCardAdapter(ExternalCreditCardAPI creditCard) {
        this.creditCard = creditCard;
    }

    @Override
    public void processPayment(String recipient, double amount) {
        creditCard.processCard(recipient, amount);
    }
}
