package dosw.bitacora.corte1.semana2.patrones.Ejercicio1;

/**
 * Implementación concreta de Notificacion para mensajes SMS.
 * Contiene el número de teléfono y el mensaje.
 * Muestra por pantalla la simulación del envío.
 */
public class NotificacionSMS implements Notificacion {
    private int numero;
    private String mensaje;

    public NotificacionSMS(int numero, String mensaje) {
        this.numero = numero;
        this.mensaje = mensaje;
    }

    @Override
    public void enviar() {
        System.out.println("Enviado al número " + numero);
        System.out.println(mensaje);
    }
}