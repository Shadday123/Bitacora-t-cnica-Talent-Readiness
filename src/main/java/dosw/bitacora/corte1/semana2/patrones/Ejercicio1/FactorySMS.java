package dosw.bitacora.corte1.semana2.patrones.Ejercicio1;

/**
 * Factory concreta para crear notificaciones de tipo SMS.
 * Extiende la clase Factory y define la creación de NotificacionSMS.
 * Convierte el destinatario a un número entero para el SMS.
 */
public class FactorySMS extends Factory {

    @Override
    public Notificacion crearNotificacion(String destinatario, String mensaje) {
        int nuevoNumero = Integer.parseInt(destinatario);
        return new NotificacionSMS(nuevoNumero, mensaje);
    }
}