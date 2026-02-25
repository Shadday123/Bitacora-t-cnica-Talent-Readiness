package dosw.bitacora.semana3.bridge;

public abstract class Forma {
    Color color;
    public abstract void dibujar();
    public Forma(Color color){
        this.color = color;
    }
}
