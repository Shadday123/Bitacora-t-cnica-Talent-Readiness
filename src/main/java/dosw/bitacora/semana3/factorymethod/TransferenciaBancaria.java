package dosw.bitacora.semana3.factorymethod;

public class TransferenciaBancaria implements Payment{
    @Override
    public void pay(double amount) {
        System.out.print("Pago con transferencia bancaria de credito por $ " + amount);
    }
}
