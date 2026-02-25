package dosw.bitacora.semana3.decorator;

public abstract class BarcoBaseDecorator implements Barco{
    private Barco barco;

    public BarcoBaseDecorator(Barco barco) {
        this.barco = barco;
    }
}
