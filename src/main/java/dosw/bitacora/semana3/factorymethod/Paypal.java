package dosw.bitacora.semana3.factorymethod;

public class Paypal implements Payment{
    @Override
    public void pay(double amount) {
        System.out.print("Pago con Paypal por $ " + amount);
    }
}
