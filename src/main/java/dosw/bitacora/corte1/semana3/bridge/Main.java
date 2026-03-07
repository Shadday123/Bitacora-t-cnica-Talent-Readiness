package dosw.bitacora.corte1.semana3.bridge;

public class Main {
    public static void main(String[] args){
        Forma circuloRojo = new Circulo((new Rojo()));
        Forma cuadradoRojo = new Cuadrado((new Rojo()));

        Forma circuloAzul = new Circulo((new Azul()));
        Forma cuadradoAzul = new Cuadrado((new Azul()));

        circuloAzul.dibujar();
        circuloRojo.dibujar();
        cuadradoAzul.dibujar();
        cuadradoRojo.dibujar();
    }
}
