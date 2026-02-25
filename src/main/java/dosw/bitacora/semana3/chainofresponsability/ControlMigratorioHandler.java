package dosw.bitacora.semana3.chainofresponsability;

public abstract class ControlMigratorioHandler implements ControlMigratorio{
    protected ControlMigratorio siguiente;

    public void setSiguiente(ControlMigratorio handler){
        this.siguiente = handler;
    }

    @Override
    public abstract void procesar(IngresoRequest request);
}
