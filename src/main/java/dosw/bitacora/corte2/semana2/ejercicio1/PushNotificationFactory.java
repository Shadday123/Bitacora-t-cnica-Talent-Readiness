package dosw.bitacora.corte2.semana2.ejercicio1;

public class PushNotificationFactory extends NotificationFactory {
    @Override
    public NotificationChannel createChannel() {
        return new PushChannel();
    }
}
