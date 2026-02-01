package dosw.bitacora.semana2.patrones.Ejercicio1;

public class NotificacionSMS implements Notificacion{
    private int numero;
    private String mensaje;

    public NotificacionSMS (int numero, String mensaje){
        this.numero = numero;
        this.mensaje = mensaje;
    }

    @Override
    public void enviar() {
        System.out.println("Enviado al numero" + numero);
        System.out.println(mensaje);
    }
}
