package dosw.bitacora.corte1.semana3.factorymethod;

public class Paypal implements Payment{
    @Override
    public void pay(double amount) {
        System.out.print("Pago con Paypal por $ " + amount);
    }
}
