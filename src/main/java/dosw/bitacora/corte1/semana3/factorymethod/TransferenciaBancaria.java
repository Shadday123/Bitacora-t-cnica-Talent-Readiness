package dosw.bitacora.corte1.semana3.factorymethod;

public class TransferenciaBancaria implements Payment{
    @Override
    public void pay(double amount) {
        System.out.print("Pago con transferencia bancaria de credito por $ " + amount);
    }
}
