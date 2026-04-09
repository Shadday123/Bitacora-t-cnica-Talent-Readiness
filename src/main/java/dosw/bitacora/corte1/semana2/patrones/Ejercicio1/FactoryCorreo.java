package dosw.bitacora.corte1.semana2.patrones.Ejercicio1;

/**
 * Factory concreta para crear notificaciones de tipo Correo.
 * Extiende la clase Factory y define la creación de NotificacionCorreo.
 */
public class FactoryCorreo extends Factory {

    @Override
    protected Notificacion crearNotificacion(String destinatario, String mensaje) {
        return new NotificacionCorreo(mensaje, destinatario);
    }
}