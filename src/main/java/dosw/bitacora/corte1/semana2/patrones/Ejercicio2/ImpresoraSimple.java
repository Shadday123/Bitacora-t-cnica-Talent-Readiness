package dosw.bitacora.corte1.semana2.patrones.Ejercicio2;

/**
 * Implementación simple de la interfaz Impresora.
 *
 * Esta clase imprime únicamente el texto del mensaje
 * sin agregar información adicional.
 */
public class ImpresoraSimple implements Impresora {

    /**
     * Imprime en consola el mensaje recibido.
     *
     * @param mensaje el texto del mensaje a imprimir
     */
    @Override
    public void imprimir(String mensaje) {
        System.out.println(mensaje);
    }
}
