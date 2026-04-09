package dosw.bitacora.corte2.semana2.ejercicio2;

// API externa simulada de transferencia bancaria
public class ExternalBankTransferAPI {
    public void transfer(String bankAccount, String routing, double amount) {
        System.out.println("Banco: cuenta=" + bankAccount + " routing=" + routing + " monto=$" + amount);
    }
}
