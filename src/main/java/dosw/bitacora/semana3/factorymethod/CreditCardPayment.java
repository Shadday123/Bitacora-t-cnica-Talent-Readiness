package dosw.bitacora.semana3.factorymethod;

public class CreditCardPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.print("Pago con tarjeta de credito por $ " + amount);
    }
}
