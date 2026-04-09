package dosw.bitacora.corte2.semana2.ejercicio2;

// Factory Method: crea el adaptador correcto según el tipo de proveedor
public class PaymentProcessorFactory {

    private PaymentProcessorFactory() {}

    public static PaymentProcessor create(String type) {
        return switch (type.toLowerCase()) {
            case "paypal"       -> new PayPalAdapter(new ExternalPayPalAPI());
            case "stripe"       -> new StripeAdapter(new ExternalStripeAPI());
            case "creditcard"   -> new CreditCardAdapter(new ExternalCreditCardAPI());
            case "banktransfer" -> new BankTransferAdapter(new ExternalBankTransferAPI(), "021000021");
            default -> throw new IllegalArgumentException("Proveedor desconocido: " + type);
        };
    }
}
