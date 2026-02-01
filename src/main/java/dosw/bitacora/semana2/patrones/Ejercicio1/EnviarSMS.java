package dosw.bitacora.semana2.patrones.Ejercicio1;

public class EnviarSMS extends Factory{


    @Override
    public Notificacion crearNotificacion(String numero, String mensaje) {
        int nuevoNumero = Integer.parseInt(numero);
        return new NotificacionSMS(nuevoNumero, mensaje);
    }

    @Override
    public void enviarNotificacion(String numero, String mensaje) {
        Notificacion notificacion = crearNotificacion(numero, mensaje);
        notificacion.enviar();
        ;
    }
}
