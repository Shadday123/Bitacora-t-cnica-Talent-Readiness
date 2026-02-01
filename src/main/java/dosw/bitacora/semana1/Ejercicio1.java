package dosw.bitacora.semana1;

import java.util.List;

public class Ejercicio1 {
    public List<Integer> ordenarNumeros(List<Integer> lista){
        List<Integer> numeros = lista.stream()
                .filter(p -> p > 10)
                .toList();
        return numeros;
    }
}


