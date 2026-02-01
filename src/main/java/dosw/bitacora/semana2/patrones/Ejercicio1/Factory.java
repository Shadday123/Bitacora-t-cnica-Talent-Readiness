package dosw.bitacora.semana2.patrones.Ejercicio1;

public abstract class Factory{

    public abstract void enviarNotificacion(String tipo, String mensaje);

    protected abstract Notificacion crearNotificacion(String tipo, String mensaje);

    private Notificacion crearNotificacion(String mensaje){
        Notificacion notificacion = new NotificacionPUSH(mensaje);
        return notificacion;
    }
}
