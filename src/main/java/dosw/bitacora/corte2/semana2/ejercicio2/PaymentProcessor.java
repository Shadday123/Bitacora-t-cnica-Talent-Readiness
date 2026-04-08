package dosw.bitacora.corte2.semana2.ejercicio2;

// Interfaz interna del sistema de pagos
public interface PaymentProcessor {
    void processPayment(String recipient, double amount);
}
