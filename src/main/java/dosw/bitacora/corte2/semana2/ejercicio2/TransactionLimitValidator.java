package dosw.bitacora.corte2.semana2.ejercicio2;

public class TransactionLimitValidator extends PaymentValidator {

    private final double limit;

    public TransactionLimitValidator(double limit) {
        this.limit = limit;
    }

    @Override
    public boolean validate(PaymentRequest request) {
        if (request.getAmount() > limit) {
            System.out.println("Validación fallida: límite de transacción superado.");
            return false;
        }
        return validateNext(request);
    }
}
