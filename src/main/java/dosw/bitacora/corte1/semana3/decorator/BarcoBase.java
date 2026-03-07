package dosw.bitacora.corte1.semana3.decorator;

public class BarcoBase implements Barco{
    @Override
    public String getDecripcion() {
        return "Barco base";
    }

    @Override
    public int poderAtaque() {
        return 0;
    }

    @Override
    public int defensa() {
        return 0;
    }
}
