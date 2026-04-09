package dosw.bitacora.corte2.semana2.ejercicio2;

// Chain of Responsibility: cada validador decide si pasa al siguiente
public abstract class PaymentValidator {

    protected PaymentValidator next;

    public PaymentValidator setNext(PaymentValidator next) {
        this.next = next;
        return next;
    }

    public abstract boolean validate(PaymentRequest request);

    protected boolean validateNext(PaymentRequest request) {
        if (next == null) return true;
        return next.validate(request);
    }
}
