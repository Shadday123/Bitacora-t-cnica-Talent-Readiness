package dosw.bitacora.corte2.semana2.ejercicio1;

// Factory Method: subclases deciden qué canal crear
public abstract class NotificationFactory {

    public abstract NotificationChannel createChannel();

    public void sendNotification(String to, String message) {
        NotificationChannel channel = createChannel();
        NotificationService service = NotificationService.getInstance();
        service.setChannel(channel);
        service.notify(to, message);
    }
}
