package dosw.bitacora.corte1.semana3.decorator;

public class AntitorpedosDecorator extends BarcoBaseDecorator{
    public AntitorpedosDecorator(Barco barco) {
        super(barco);
    }

    @Override
    public String getDecripcion() {
        return "Antitorpedo";
    }

    @Override
    public int poderAtaque() {
        return 20;
    }

    @Override
    public int defensa() {
        return 0;
    }
}
