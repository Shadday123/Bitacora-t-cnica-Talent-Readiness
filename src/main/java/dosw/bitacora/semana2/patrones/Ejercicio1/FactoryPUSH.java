package dosw.bitacora.semana2.patrones.Ejercicio1;

public class FactoryPUSH extends Factory {

    @Override
    protected Notificacion crearNotificacion(String parametro, String mensaje) {
        return new NotificacionPUSH(mensaje);
    }
}
