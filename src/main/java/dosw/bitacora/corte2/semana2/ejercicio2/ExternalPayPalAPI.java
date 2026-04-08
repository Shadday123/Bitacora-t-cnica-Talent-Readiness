package dosw.bitacora.corte2.semana2.ejercicio2;

// API externa simulada de PayPal
public class ExternalPayPalAPI {
    public void makePayment(String account, double amount) {
        System.out.println("PayPal: cuenta=" + account + " monto=$" + amount);
    }
}
