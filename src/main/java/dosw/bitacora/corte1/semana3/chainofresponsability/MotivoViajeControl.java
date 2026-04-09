package dosw.bitacora.corte1.semana3.chainofresponsability;

public class MotivoViajeControl extends ControlMigratorioHandler{
    @Override
    public void procesar(IngresoRequest request) {
        boolean MotivoViaje = request.getMotivoValido();
        if(MotivoViaje == true){
            siguiente.procesar(request);
        }
        else{
            request.setAprobado(false);
        }
    }
}
