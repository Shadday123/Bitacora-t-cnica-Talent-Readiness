package dosw.bitacora.corte2.semana2.ejercicio1;

public class SMSNotificationFactory extends NotificationFactory {
    @Override
    public NotificationChannel createChannel() {
        return new SMSChannel();
    }
}
