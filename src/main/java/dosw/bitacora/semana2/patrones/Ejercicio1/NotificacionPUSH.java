package dosw.bitacora.semana2.patrones.Ejercicio1;

public class NotificacionPUSH implements Notificacion{
    private String mensaje;
    public NotificacionPUSH(String mensaje){
        this.mensaje = mensaje;
    }

    @Override
    public void enviar() {
        System.out.println("Enviado al push");
        System.out.println(mensaje);
    }

}
