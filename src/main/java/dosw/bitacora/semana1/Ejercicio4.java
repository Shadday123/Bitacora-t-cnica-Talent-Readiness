package dosw.bitacora.semana1;

import java.util.List;

public class Ejercicio4 {
    public List<String> obtenerNombres(List<Estudiante> estudiantes){
        List<String> nombres = estudiantes.stream()
                .filter(e -> e.getAge() > 18)
                .map(Estudiante :: getName)
                .toList();
        return nombres;
    }
}
