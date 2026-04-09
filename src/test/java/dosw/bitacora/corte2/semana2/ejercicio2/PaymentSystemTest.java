package dosw.bitacora.corte2.semana2.ejercicio2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaymentSystemTest {

    private PaymentService service;

    @BeforeEach
    void setUp() {
        BalanceValidator balance = new BalanceValidator();
        FraudValidator fraud = new FraudValidator();
        TransactionLimitValidator limit = new TransactionLimitValidator(5000);
        balance.setNext(fraud).setNext(limit);
        service = new PaymentService(balance);
    }

    @Test
    void testPagoValidoPayPal() {
        PaymentRequest request = new PaymentRequest("cuenta@paypal.com", 100, 500);
        PaymentProcessor processor = PaymentProcessorFactory.create("paypal");
        assertTrue(service.process(request, processor));
    }

    @Test
    void testPagoValidoStripe() {
        PaymentRequest request = new PaymentRequest("tok_visa", 200, 1000);
        PaymentProcessor processor = PaymentProcessorFactory.create("stripe");
        assertTrue(service.process(request, processor));
    }

    @Test
    void testPagoValidoCreditCard() {
        PaymentRequest request = new PaymentRequest("4111111111111111", 300, 1000);
        PaymentProcessor processor = PaymentProcessorFactory.create("creditcard");
        assertTrue(service.process(request, processor));
    }

    @Test
    void testPagoValidoBankTransfer() {
        PaymentRequest request = new PaymentRequest("123456789", 400, 1000);
        PaymentProcessor processor = PaymentProcessorFactory.create("banktransfer");
        assertTrue(service.process(request, processor));
    }

    @Test
    void testSaldoInsuficiente() {
        PaymentRequest request = new PaymentRequest("destino", 1000, 50);
        PaymentProcessor processor = PaymentProcessorFactory.create("paypal");
        assertFalse(service.process(request, processor));
    }

    @Test
    void testFraudeDetectado() {
        PaymentRequest request = new PaymentRequest("destino", 15000, 20000);
        PaymentProcessor processor = PaymentProcessorFactory.create("stripe");
        assertFalse(service.process(request, processor));
    }

    @Test
    void testLimiteSuperado() {
        PaymentRequest request = new PaymentRequest("destino", 6000, 10000);
        PaymentProcessor processor = PaymentProcessorFactory.create("creditcard");
        assertFalse(service.process(request, processor));
    }

    @Test
    void testAdaptadorPayPal() {
        assertInstanceOf(PayPalAdapter.class, PaymentProcessorFactory.create("paypal"));
    }

    @Test
    void testAdaptadorStripe() {
        assertInstanceOf(StripeAdapter.class, PaymentProcessorFactory.create("stripe"));
    }

    @Test
    void testAdaptadorCreditCard() {
        assertInstanceOf(CreditCardAdapter.class, PaymentProcessorFactory.create("creditcard"));
    }

    @Test
    void testAdaptadorBankTransfer() {
        assertInstanceOf(BankTransferAdapter.class, PaymentProcessorFactory.create("banktransfer"));
    }

    @Test
    void testProveedorDesconocido() {
        assertThrows(IllegalArgumentException.class,
                () -> PaymentProcessorFactory.create("bitcoin"));
    }

    @Test
    void testSinValidadorProcesaDirecto() {
        PaymentService sinValidacion = new PaymentService(null);
        PaymentRequest request = new PaymentRequest("destino", 9999, 1);
        PaymentProcessor processor = PaymentProcessorFactory.create("paypal");
        assertTrue(sinValidacion.process(request, processor));
    }
}
