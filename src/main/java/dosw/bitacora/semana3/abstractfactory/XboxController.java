package dosw.bitacora.semana3.abstractfactory;

public class XboxController implements Controller{
    @Override
    public void connect() {
        System.out.println("Control de Xbox contectado");
    }
}
