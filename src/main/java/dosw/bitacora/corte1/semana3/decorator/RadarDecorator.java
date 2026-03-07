package dosw.bitacora.corte1.semana3.decorator;

public class RadarDecorator extends BarcoBaseDecorator{
    public RadarDecorator(Barco barco) {
        super(barco);
    }

    @Override
    public String getDecripcion() {
        return "Radar";
    }

    @Override
    public int poderAtaque() {
        return 10;
    }

    @Override
    public int defensa() {
        return 0;
    }
}
