package dosw.bitacora.corte2.semana2.ejercicio1;

// Singleton: una sola instancia centraliza el envío de notificaciones
public class NotificationService {

    private static NotificationService instance;
    private NotificationChannel channel;

    private NotificationService() {}

    public static NotificationService getInstance() {
        if (instance == null) {
            instance = new NotificationService();
        }
        return instance;
    }

    public void setChannel(NotificationChannel channel) {
        this.channel = channel;
    }

    public void notify(String to, String message) {
        if (channel == null) {
            throw new IllegalStateException("Canal no configurado");
        }
        channel.send(to, message);
    }
}
