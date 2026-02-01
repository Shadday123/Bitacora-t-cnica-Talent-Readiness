package dosw.bitacora.semana2.patrones.Ejercicio1;

public class EnviarCorreo extends Factory{
    @Override
    public void enviarNotificacion(String correo, String mensaje) {
        Notificacion notificacion = crearNotificacion(correo,mensaje);
        notificacion.enviar();
    }

    @Override
    protected Notificacion crearNotificacion(String correo, String mensaje) {
        return new NotificacionCorreo(mensaje, correo);
    }
}
