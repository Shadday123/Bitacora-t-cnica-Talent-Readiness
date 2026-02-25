package dosw.bitacora.semana3.factorymethod;

public class CreditCardProcessor extends PaymentProcessor{
    @Override
    protected Payment createPayment(){
        return new CreditCardPayment();
    }

    @Override
    public void processPayment(double amount){
        Payment creditCard = createPayment();
        creditCard.pay(amount);
    }
}
