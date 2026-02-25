package dosw.bitacora.semana3.abstractfactory;

public class PlaystationController implements Controller{
    @Override
    public void connect() {
        System.out.println("Control de Playstation contectado");
    }
}
