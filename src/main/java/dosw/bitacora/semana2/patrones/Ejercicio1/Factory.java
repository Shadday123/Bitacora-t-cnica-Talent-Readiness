package dosw.bitacora.semana2.patrones.Ejercicio1;

public abstract class Factory{

    public void enviarNotificacion(String tipo, String mensaje){
        Notificacion n = crearNotificacion(tipo, mensaje);
        n.enviar();
    }

    protected abstract Notificacion crearNotificacion(String tipo, String mensaje);


}
