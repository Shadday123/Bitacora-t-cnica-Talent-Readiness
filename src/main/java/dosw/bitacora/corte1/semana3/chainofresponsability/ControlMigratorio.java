package dosw.bitacora.corte1.semana3.chainofresponsability;

public interface ControlMigratorio {

    void setSiguiente(ControlMigratorio handler);

    void procesar (IngresoRequest request);


}
