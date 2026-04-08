package dosw.bitacora.corte2.semana2.ejercicio1;

// Strategy: define el contrato de envío para cada canal
public interface NotificationChannel {
    void send(String to, String message);
}
