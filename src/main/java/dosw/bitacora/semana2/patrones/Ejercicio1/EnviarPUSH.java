package dosw.bitacora.semana2.patrones.Ejercicio1;

public class EnviarPUSH extends Factory {
    @Override
    public void enviarNotificacion(String tipo, String mensaje) {
        Notificacion notificacion = crearNotificacion(tipo, mensaje);
        notificacion.enviar();
    }

    @Override
    protected Notificacion crearNotificacion(String tipo, String mensaje) {
        return new NotificacionPUSH(mensaje);
    }
}
