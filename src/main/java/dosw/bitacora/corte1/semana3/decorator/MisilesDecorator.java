package dosw.bitacora.corte1.semana3.decorator;

public class MisilesDecorator extends BarcoBaseDecorator{
    public MisilesDecorator(Barco barco) {
        super(barco);
    }

    @Override
    public String getDecripcion() {
        return "Miiles";
    }

    @Override
    public int poderAtaque() {
        return 40;
    }

    @Override
    public int defensa() {
        return 0;
    }
}
