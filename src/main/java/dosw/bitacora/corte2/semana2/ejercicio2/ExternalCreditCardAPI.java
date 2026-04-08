package dosw.bitacora.corte2.semana2.ejercicio2;

// API externa simulada de tarjeta de crédito
public class ExternalCreditCardAPI {
    public void processCard(String cardNumber, double amount) {
        System.out.println("Tarjeta: numero=" + cardNumber + " monto=$" + amount);
    }
}
