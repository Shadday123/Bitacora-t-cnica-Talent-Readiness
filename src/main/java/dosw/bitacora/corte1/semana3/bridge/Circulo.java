package dosw.bitacora.corte1.semana3.bridge;

public class Circulo extends Forma{
    public Circulo(Color color){
        super(color);
    }

    @Override
    public void dibujar() {
        System.out.println("Dibujando circulo");
        color.dibujar();
    }
}
