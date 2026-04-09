package dosw.bitacora.corte2.semana2.ejercicio1;

public class SMSChannel implements NotificationChannel {
    @Override
    public void send(String to, String message) {
        System.out.println("SMS -> " + to + ": " + message);
    }
}
