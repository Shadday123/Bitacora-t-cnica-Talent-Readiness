package dosw.bitacora.corte1.semana3.bridge;

public class Cuadrado extends Forma{
    public Cuadrado(Color color) {
        super(color);
    }
    @Override
    public void dibujar() {
        System.out.println("Dibujando cuadrado");
        color.dibujar();
    }
}
