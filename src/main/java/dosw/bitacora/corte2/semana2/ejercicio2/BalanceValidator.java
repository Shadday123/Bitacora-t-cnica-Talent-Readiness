package dosw.bitacora.corte2.semana2.ejercicio2;

public class BalanceValidator extends PaymentValidator {
    @Override
    public boolean validate(PaymentRequest request) {
        if (request.getAccountBalance() < request.getAmount()) {
            System.out.println("Validación fallida: saldo insuficiente.");
            return false;
        }
        return validateNext(request);
    }
}
