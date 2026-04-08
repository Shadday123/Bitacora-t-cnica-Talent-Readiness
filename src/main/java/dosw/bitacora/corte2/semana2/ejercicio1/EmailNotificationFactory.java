package dosw.bitacora.corte2.semana2.ejercicio1;

public class EmailNotificationFactory extends NotificationFactory {
    @Override
    public NotificationChannel createChannel() {
        return new EmailChannel();
    }
}
