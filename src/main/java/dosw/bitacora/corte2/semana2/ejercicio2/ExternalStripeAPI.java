package dosw.bitacora.corte2.semana2.ejercicio2;

// API externa simulada de Stripe
public class ExternalStripeAPI {
    public void charge(String token, int amountCents) {
        System.out.println("Stripe: token=" + token + " centavos=" + amountCents);
    }
}
