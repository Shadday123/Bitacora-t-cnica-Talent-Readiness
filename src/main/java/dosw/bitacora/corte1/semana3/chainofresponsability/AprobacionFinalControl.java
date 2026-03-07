package dosw.bitacora.corte1.semana3.chainofresponsability;

public class AprobacionFinalControl extends ControlMigratorioHandler{
    @Override
    public void procesar(IngresoRequest request) {
        request.setAprobado(true);
    }
}
