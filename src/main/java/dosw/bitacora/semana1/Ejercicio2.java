package dosw.bitacora.semana1;

import java.util.List;

public class Ejercicio2 {

    public long palabras(List<String> palabras){
        long nuevas_palabras = palabras.stream()
                .filter( p -> p.length() > 4)
                .sorted()
                .map(String::toUpperCase)
                .count();
        return nuevas_palabras;
    }}
