package dosw.bitacore.corte2.semana1;

import dosw.bitacora.corte1.semana1.Estudiante;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DOWSAnalytics {
    List<Student> estudiantes;


    public List<Student> equiposAzules(){
        List<Student> equipoAzul = estudiantes.stream()
                .filter(e -> e.team == "AZUL")
                .toList();
        return equipoAzul;
    }

    public List<String> nombresEstudiantes(){
        List<String> nombres = estudiantes.stream()
                .map(e -> e.name)
                .sorted()
                .toList();

        return nombres;
    }

    public String materiaConMasReprobaciones(List<Student> students) {
        return students.stream()
                .flatMap(s -> s.grades.stream())
                .filter(g -> !g.passed)
                .collect(Collectors.groupingBy(g -> g.subject, Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .get()
                .getKey();
    }}
