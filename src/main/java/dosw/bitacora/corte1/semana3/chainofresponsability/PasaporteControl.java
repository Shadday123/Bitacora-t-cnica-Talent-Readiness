package dosw.bitacora.corte1.semana3.chainofresponsability;

public class PasaporteControl extends ControlMigratorioHandler {

    @Override
    public void procesar(IngresoRequest request) {
        boolean verificarPasaporte = request.getPasaporteValido();
        if (verificarPasaporte){
            siguiente.procesar(request);
        }
        else{
            request.setAprobado(false);
        }
    }
}
