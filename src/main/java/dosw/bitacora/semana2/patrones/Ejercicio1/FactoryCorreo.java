package dosw.bitacora.semana2.patrones.Ejercicio1;

public class FactoryCorreo extends Factory{

    @Override
    protected Notificacion crearNotificacion(String parametro, String mensaje) {
        return new NotificacionCorreo(mensaje, tipo);
    }

}
