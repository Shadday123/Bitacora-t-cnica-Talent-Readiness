package dosw.bitacora.corte2.semana2.ejercicio2;

public class FraudValidator extends PaymentValidator {

    private static final double FRAUD_THRESHOLD = 10_000.0;

    @Override
    public boolean validate(PaymentRequest request) {
        if (request.getAmount() > FRAUD_THRESHOLD) {
            System.out.println("Validación fallida: posible fraude detectado.");
            return false;
        }
        return validateNext(request);
    }
}
