package dosw.bitacora.semana3.chainofresponsability;

public interface ControlMigratorio {

    void setSiguiente(ControlMigratorio handler);

    void procesar (IngresoRequest request);


}
