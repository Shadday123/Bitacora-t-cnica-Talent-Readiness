package dosw.bitacora.corte1.semana1;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que procesa una lista de transacciones y valida su estado de aprobación.
 */
public class Ejercicio5 {

    /**
     * Recorre una lista de transacciones, imprime la información de cada una
     * y verifica si existe al menos una transacción no aprobada.
     *
     * Durante el recorrido se muestra por consola el id, la cantidad
     * y el estado de aprobación de cada transacción.
     *
     * @param transacciones la lista de transacciones a procesar
     * @return {@code true} si existe al menos una transacción no aprobada,
     *         {@code false} si todas están aprobadas
     * @throws NullPointerException si la lista o alguna transacción es null
     */
    public boolean recibirTransacciones(List<Transaccion> transacciones) {
        boolean filtro = transacciones.stream()
                .peek(p -> System.out.println(
                        "ID:" + p.getId() +
                                "  Cantidad:" + p.getAmount() +
                                "  Aprobado:" + p.isApproved()))
                .anyMatch(p -> !p.isApproved());

        return filtro;
    }

    /**
     * Método principal que crea transacciones de ejemplo,
     * las almacena en una lista y evalúa si hay transacciones no aprobadas.
     *
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        Transaccion t1 = new Transaccion("1", 100.0, true);
        Transaccion t2 = new Transaccion("2", 250.0, true);
        Transaccion t3 = new Transaccion("3", 50.0, false);

        List<Transaccion> transacciones = new ArrayList<>();
        transacciones.add(t1);
        transacciones.add(t2);
        transacciones.add(t3);

        Ejercicio5 ejercicio = new Ejercicio5();
        boolean hayNoApprobations = ejercicio.recibirTransacciones(transacciones);

        System.out.println("\n¿Hay transacciones no aprobadas? " + hayNoApprobations);
    }
}
