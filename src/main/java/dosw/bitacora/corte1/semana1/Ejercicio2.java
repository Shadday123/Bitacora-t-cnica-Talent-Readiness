package dosw.bitacora.corte1.semana1;

import java.util.List;

public class Ejercicio2 {

    /**
     * Cuenta cuántas palabras de una lista tienen más de 4 caracteres,
     * luego las ordena alfabéticamente y las transforma a mayúsculas.
     *
     * El resultado final es únicamente la cantidad de palabras
     * que cumplen la condición.
     *
     * @param palabras la lista de palabras a procesar
     * @return la cantidad de palabras con más de 4 caracteres
     */

    public long palabras(List<String> palabras) {
        long nuevas_palabras = palabras.stream()
                .filter(p -> p.length() > 4)
                .sorted()
                .map(String::toUpperCase)
                .count();
        return nuevas_palabras;
    }
}
