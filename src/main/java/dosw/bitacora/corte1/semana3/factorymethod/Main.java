package dosw.bitacora.corte1.semana3.factorymethod;

public class Main {
    public static void main(String[] args){
        PaymentProcessor processor;
        processor = new CreditCardProcessor();
        processor.processPayment(100);

        processor = new PayPalProcessor();
        processor.processPayment(250);

        processor = new BankTransferProcessor();
        processor.processPayment(500);
    }
}
