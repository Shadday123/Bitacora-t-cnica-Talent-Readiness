package dosw.bitacora.corte1.semana3.composite;

public class CepilloDeDientes implements Objeto{

    private double precio = 100;

    @Override
    public double ejecutar() {
        return precio;
    }
}
