package dosw.bitacora.corte1.semana3.decorator;

public class BlindajeDecorator extends BarcoBaseDecorator{
    public BlindajeDecorator(Barco barco) {
        super(barco);
    }

    @Override
    public String getDecripcion() {
        return "Blindaje";
    }

    @Override
    public int poderAtaque() {
        return 0;
    }

    @Override
    public int defensa() {
        return 30;
    }
}
