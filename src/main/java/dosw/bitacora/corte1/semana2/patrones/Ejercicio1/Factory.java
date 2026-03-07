package dosw.bitacora.corte1.semana2.patrones.Ejercicio1;

/**
 * Clase abstracta Factory que implementa el patrón Factory Method.
 * Define un metodo para crear objetos Notificacion sin especificar la clase concreta.
 */
public abstract class Factory {

    /**
     * Metodo que envía una notificación utilizando el Factory Method.
     * Crea una notificación con los parámetros dados y la envía.
     *
     * @param destinatario Dirección o identificador del destinatario.
     * @param mensaje Contenido del mensaje a enviar.
     */
    public void enviarNotificacion(String destinatario, String mensaje) {
        Notificacion n = crearNotificacion(destinatario, mensaje);
        n.enviar();
    }

    /**
     * Metodo abstracto que las subclases implementarán para crear una notificación específica.
     *
     * @param destinatario Dirección o identificador del destinatario.
     * @param mensaje Contenido del mensaje.
     * @return Objeto Notificacion concreto.
     */
    protected abstract Notificacion crearNotificacion(String destinatario, String mensaje);
}