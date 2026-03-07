package dosw.bitacora.corte1.semana1;

import java.util.List;

public class Ejercicio1 {

    /**
     * Filtra una lista de números enteros y devuelve una nueva lista
     * que contiene únicamente los valores mayores a 10.
     *
     * @param lista la lista de números enteros a evaluar
     * @return una lista con los números mayores a 10
     */
    public List<Integer> ordenarNumeros(List<Integer> lista) {
        List<Integer> numeros = lista.stream()
                .filter(p -> p > 10)
                .toList();
        return numeros;
    }
}
