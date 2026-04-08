package dosw.bitacora.corte2.semana2.ejercicio1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificationServiceTest {

    @BeforeEach
    void reset() {
        NotificationService.getInstance().setChannel(null);
    }

    @Test
    void testSingletonMismaInstancia() {
        NotificationService a = NotificationService.getInstance();
        NotificationService b = NotificationService.getInstance();
        assertSame(a, b);
    }

    @Test
    void testEmailFactoryCreaEmailChannel() {
        NotificationFactory factory = new EmailNotificationFactory();
        assertInstanceOf(EmailChannel.class, factory.createChannel());
    }

    @Test
    void testSMSFactoryCreaSMSChannel() {
        NotificationFactory factory = new SMSNotificationFactory();
        assertInstanceOf(SMSChannel.class, factory.createChannel());
    }

    @Test
    void testPushFactoryCreaPushChannel() {
        NotificationFactory factory = new PushNotificationFactory();
        assertInstanceOf(PushChannel.class, factory.createChannel());
    }

    @Test
    void testEnvioEmailExitoso() {
        NotificationService service = NotificationService.getInstance();
        service.setChannel(new EmailChannel());
        assertDoesNotThrow(() -> service.notify("user@mail.com", "Hola"));
    }

    @Test
    void testEnvioSMSExitoso() {
        NotificationService service = NotificationService.getInstance();
        service.setChannel(new SMSChannel());
        assertDoesNotThrow(() -> service.notify("+57300", "Hola"));
    }

    @Test
    void testEnvioPushExitoso() {
        NotificationService service = NotificationService.getInstance();
        service.setChannel(new PushChannel());
        assertDoesNotThrow(() -> service.notify("token-123", "Hola"));
    }

    @Test
    void testSinCanalLanzaExcepcion() {
        NotificationService service = NotificationService.getInstance();
        assertThrows(IllegalStateException.class, () -> service.notify("x", "y"));
    }

    @Test
    void testCambioDinamicoDeCanal() {
        NotificationService service = NotificationService.getInstance();
        service.setChannel(new EmailChannel());
        assertDoesNotThrow(() -> service.notify("a@b.com", "msg1"));
        service.setChannel(new SMSChannel());
        assertDoesNotThrow(() -> service.notify("+1234", "msg2"));
    }

    @Test
    void testFactorySendNotification() {
        NotificationFactory factory = new EmailNotificationFactory();
        assertDoesNotThrow(() -> factory.sendNotification("user@mail.com", "Test"));
    }
}
