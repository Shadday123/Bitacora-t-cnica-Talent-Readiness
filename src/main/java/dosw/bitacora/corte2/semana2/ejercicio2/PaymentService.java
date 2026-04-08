package dosw.bitacora.corte2.semana2.ejercicio2;

public class PaymentService {

    private final PaymentValidator validatorChain;

    public PaymentService(PaymentValidator validatorChain) {
        this.validatorChain = validatorChain;
    }

    public boolean process(PaymentRequest request, PaymentProcessor processor) {
        if (validatorChain != null && !validatorChain.validate(request)) {
            System.out.println("Pago rechazado.");
            return false;
        }
        processor.processPayment(request.getRecipient(), request.getAmount());
        return true;
    }
}
