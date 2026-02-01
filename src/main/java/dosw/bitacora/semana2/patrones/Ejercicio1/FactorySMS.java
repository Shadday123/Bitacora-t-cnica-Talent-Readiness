package dosw.bitacora.semana2.patrones.Ejercicio1;

public class FactorySMS extends Factory{

    @Override
    public Notificacion crearNotificacion(String parametro, String mensaje) {
        int nuevoNumero = Integer.parseInt(parametro);
        return new NotificacionSMS(nuevoNumero, mensaje);
    }
}
