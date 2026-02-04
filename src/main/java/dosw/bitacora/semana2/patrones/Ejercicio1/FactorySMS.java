package dosw.bitacora.semana2.patrones.Ejercicio1;

public class FactorySMS extends Factory{

    @Override
    public Notificacion crearNotificacion(String destinatario, String mensaje) {
        int nuevoNumero = Integer.parseInt(destinatario);
        return new NotificacionSMS(nuevoNumero, mensaje);
    }
}
