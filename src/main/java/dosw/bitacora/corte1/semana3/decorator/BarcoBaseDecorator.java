package dosw.bitacora.corte1.semana3.decorator;

public abstract class BarcoBaseDecorator implements Barco{
    private Barco barco;

    public BarcoBaseDecorator(Barco barco) {
        this.barco = barco;
    }
}
