package dosw.bitacora.semana1;

import java.util.ArrayList;
import java.util.List;

public class Ejercicio5 {
    public boolean recibirTransacciones(List<Transaccion> transacciones){
        boolean filtro = transacciones.stream()
                .peek(p -> System.out.println("ID:"+ p.getId() + "  Cantidad:"+ p.getAmount() + "  Aprobado:" + p.isApproved()))
                .anyMatch(p -> !p.isApproved());

        return filtro;

    }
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

