package dosw.bitacora.corte1.semana3.chainofresponsability;

public class AntecedentesControl extends ControlMigratorioHandler{
    @Override
    public void procesar(IngresoRequest request) {
        boolean AntecetendesLimpios = request.getAntecedentesLimpios();
        if(AntecetendesLimpios == true){
            siguiente.procesar(request);
        }
        else{
            request.setAprobado(false);
        }
    }
}
