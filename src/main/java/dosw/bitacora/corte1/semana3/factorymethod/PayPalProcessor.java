package dosw.bitacora.corte1.semana3.factorymethod;

public class PayPalProcessor extends PaymentProcessor{
    @Override
    protected Payment createPayment(){
        return new Paypal();
    }

    @Override
    public void processPayment(double amount){
        Payment payPal = createPayment();
        payPal.pay(amount);
    }
}
