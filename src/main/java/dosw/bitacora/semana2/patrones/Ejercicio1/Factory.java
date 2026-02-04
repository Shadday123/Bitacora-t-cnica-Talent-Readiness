package dosw.bitacora.semana2.patrones.Ejercicio1;

public abstract class Factory{

    public void enviarNotificacion(String destinatario, String mensaje){
        Notificacion n = crearNotificacion(destinatario, mensaje);
        n.enviar();
    }

    protected abstract Notificacion crearNotificacion(String destinatario, String mensaje);


}
