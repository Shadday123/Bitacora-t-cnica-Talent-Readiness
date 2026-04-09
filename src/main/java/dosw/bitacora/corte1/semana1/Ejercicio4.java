package dosw.bitacora.corte1.semana1;

import java.util.List;

/**
 * Clase que contiene operaciones sobre listas de estudiantes.
 */
public class Ejercicio4 {

    /**
     * Obtiene los nombres de los estudiantes cuya edad es mayor a 18 años.
     *
     * El método filtra la lista de estudiantes y devuelve únicamente
     * los nombres de aquellos que cumplen con la condición de edad.
     *
     * @param estudiantes la lista de estudiantes a procesar
     * @return una lista con los nombres de los estudiantes mayores de 18 años
     */
    public List<String> obtenerNombres(List<Estudiante> estudiantes) {
        List<String> nombres = estudiantes.stream()
                .filter(e -> e.getAge() > 18)
                .map(Estudiante::getName)
                .toList();
        return nombres;
    }
}
