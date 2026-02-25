package dosw.bitacora.semana3.chainofresponsability;

public class AprobacionFinalControl extends ControlMigratorioHandler{
    @Override
    public void procesar(IngresoRequest request) {
        request.setAprobado(true);
    }
}
