package dosw.bitacora.semana3.factorymethod;

public abstract class PaymentProcessor {
    protected Payment createPayment() {
        return null;
    }
    public void processPayment(double amount){
    }
}
