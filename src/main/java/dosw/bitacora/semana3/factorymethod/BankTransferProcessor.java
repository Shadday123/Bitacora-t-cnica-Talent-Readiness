package dosw.bitacora.semana3.factorymethod;

public class BankTransferProcessor extends PaymentProcessor{
    @Override
    protected TransferenciaBancaria createPayment(){
        return new TransferenciaBancaria();
    }

    @Override
    public void processPayment(double amount){
        Payment transferenciaBancaria = createPayment();
        transferenciaBancaria.pay(amount);
    }
}
