package dosw.bitacora.corte1.semana3.abstractfactory;

public class XboxController implements Controller{
    @Override
    public void connect() {
        System.out.println("Control de Xbox contectado");
    }
}
