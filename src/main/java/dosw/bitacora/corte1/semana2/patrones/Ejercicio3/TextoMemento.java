package dosw.bitacora.corte1.semana2.patrones.Ejercicio3;

public class TextoMemento implements Memento {
    private String texto;

    public TextoMemento(String texto){
        this.texto = texto;
    }

    public String getTexto(){
        return texto;
    }
}
