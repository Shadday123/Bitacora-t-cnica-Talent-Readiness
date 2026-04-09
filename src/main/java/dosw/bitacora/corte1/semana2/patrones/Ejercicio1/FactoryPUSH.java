package dosw.bitacora.corte1.semana2.patrones.Ejercicio1;

/**
 * Factory concreta para crear notificaciones de tipo PUSH.
 * Extiende la clase Factory y define la creación de NotificacionPUSH.
 */
public class FactoryPUSH extends Factory {

    @Override
    protected Notificacion crearNotificacion(String destinatario, String mensaje) {
        return new NotificacionPUSH(mensaje);
    }
}