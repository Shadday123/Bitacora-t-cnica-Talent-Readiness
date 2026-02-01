package dosw.bitacora.semana2.patrones.Ejercicio1;

public class NotificacionCorreo implements Notificacion{
    private String correo;
    private String mensaje;

    public NotificacionCorreo(String mensaje, String correo){
        this.correo = correo;
        this.mensaje = mensaje;
    }

    @Override
    public void enviar() {
        System.out.println("Enviado al correo" + correo);
        System.out.println(mensaje);
    }
}
