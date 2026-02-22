package dosw.bitacora.semana3.abstractfactory;

public class PlaystationController implements Controller{
    @Override
    public void connect() {
        System.out.print("Control de Playstation contectado");
    }
}
