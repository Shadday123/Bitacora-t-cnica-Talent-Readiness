package dosw.bitacora.corte2.semana2.ejercicio2;

// Adapter: adapta la API de Stripe (usa centavos) a la interfaz interna
public class StripeAdapter implements PaymentProcessor {

    private final ExternalStripeAPI stripe;

    public StripeAdapter(ExternalStripeAPI stripe) {
        this.stripe = stripe;
    }

    @Override
    public void processPayment(String recipient, double amount) {
        int cents = (int) (amount * 100);
        stripe.charge(recipient, cents);
    }
}
