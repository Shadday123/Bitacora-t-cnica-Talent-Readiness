package dosw.bitacora.corte1.semana2.patrones.Ejercicio1;

/**
 * Implementación concreta de Notificacion para mensajes de Correo.
 * Contiene el correo del destinatario y el mensaje.
 * Muestra por pantalla la simulación del envío.
 */
public class NotificacionCorreo implements Notificacion {
    private String correo;
    private String mensaje;

    public NotificacionCorreo(String mensaje, String correo) {
        this.correo = correo;
        this.mensaje = mensaje;
    }

    @Override
    public void enviar() {
        System.out.println("Enviado al correo " + correo);
        System.out.println(mensaje);
    }
}