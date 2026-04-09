package dosw.bitacora.corte1.semana2.patrones.Ejercicio3;

/**
 * Clase EditorDeTexto
 *
 */
public class EditorDeTexto {

    /**
     * Estado interno del editor.
     */
    private String texto;

    /**
     * Constructor del EditorDeTexto.
     *
     * Inicializa el editor con un texto inicial.
     * La creación del SalvadorDeMementos representa la asociación
     * con el Caretaker, encargado de gestionar el historial de estados.
     *
     * @param texto Texto inicial del editor
     */
    public EditorDeTexto(String texto){
        this.texto = texto;
        new SalvadorDeMementos(this);
    }

    /**
     * Crea un Memento que contiene una copia del estado actual del texto.
     *
     * @return un objeto TextoMemento con el estado actual del texto
     */
    public TextoMemento save(){
        return new TextoMemento(texto);
    }

    /**
     * Restaura el estado interno del editor a partir de un Memento.
     *
     * El EditorDeTexto es el único que puede interpretar el contenido
     * del Memento y modificar su estado interno.
     *
     * @param tm Memento que contiene un estado previo del texto
     */
    public void restaurarTexto(TextoMemento tm){
        this.texto = tm.getTexto();
    }
}

