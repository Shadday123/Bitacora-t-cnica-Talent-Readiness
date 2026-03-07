package dosw.bitacora.corte1.semana2.patrones.Ejercicio1;

/**
 * Implementación concreta de Notificacion para mensajes PUSH.
 * Contiene el mensaje y muestra por pantalla la simulación del envío.
 */
public class NotificacionPUSH implements Notificacion {
    private String mensaje;

    public NotificacionPUSH(String mensaje) {
        this.mensaje = mensaje;
    }

    @Override
    public void enviar() {
        System.out.println("Enviado al push");
        System.out.println(mensaje);
    }
}