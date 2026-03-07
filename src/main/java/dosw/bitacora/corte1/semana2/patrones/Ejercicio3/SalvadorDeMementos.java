package dosw.bitacora.corte1.semana2.patrones.Ejercicio3;

import java.util.ArrayList;

/**
 * Es el responsable de almacenar y gestionar el historial
 * de estados (Mementos) del EditorDeTexto, permitiendo
 * operaciones como guardar y deshacer cambios.
 */
public class SalvadorDeMementos {

    /**
     * Se utiliza únicamente para solicitar la creación
     * y restauración de Mementos.
     */
    private EditorDeTexto editor;

    /**
     * Historial de Mementos.
     */
    private ArrayList<Memento> listaMementos;

    /**
     * Constructor
     *
     * @param editorDeTexto Referencia al EditorDeTexto cuyo estado
     *                      será almacenado y restaurado
     */
    public SalvadorDeMementos(EditorDeTexto editorDeTexto) {
        this.editor = editorDeTexto;
        listaMementos = new ArrayList<>();
    }

    /**
     * Guarda el estado actual del EditorDeTexto.
     *
     * Solicita al Originator la creación de un Memento
     * y lo almacena en la lista sin conocer su contenido.
     */
    public void guardarTexto(){
        Memento m = editor.save();
        listaMementos.add(m);
    }

    /**
     * Restaura el último estado guardado (undo).
     * Obtiene el último Memento almacenado, lo elimina
     * del historial y solicita al EditorDeTexto que
     * restaure su estado a partir de él.
     */
    public void undo(){
        Memento texto = listaMementos.getLast();
        listaMementos.removeLast();
        editor.restaurarTexto((TextoMemento) texto);
    }
}
