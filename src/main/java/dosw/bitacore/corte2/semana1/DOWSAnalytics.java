package dosw.bitacore.corte2.semana1;

import dosw.bitacora.corte1.semana1.Estudiante;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DOWSAnalytics {


    public static List<Student> equiposAzules(List<Student> estudiantes){
        List<Student> equipoAzul = estudiantes.stream()
                .filter(e -> e.team == "AZUL")
                .toList();
        return equipoAzul;
    }

    public static List<String> nombresEstudiantes(List<Student> estudiantes){
        List<String> nombres = estudiantes.stream()
                .map(e -> e.name)
                .sorted()
                .toList();

        return nombres;
    }

    public static double promedioTotal(List<Student> estudiantes){
        long materias = (estudiantes.stream()
                .flatMap(e -> e.grades.stream())
                .count());

        double total = estudiantes.stream()
                .flatMap(g -> g.grades.stream())
                .mapToDouble(g -> g.score)
                .sum();
        try {
            return total / materias;
        }
        catch(Exception e){
            return 0;
        }
    }



    public static String materiaConMasReprobaciones(List<Student> estudiantes) {
        return estudiantes.stream()
                .flatMap(s -> s.grades.stream())
                .filter(g -> !g.passed)
                .collect(Collectors.groupingBy(g -> g.subject, Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .get()
                .getKey();}

    public static Map<String,Long> estudianteConPromedio(List<Student> estudiantes) {
        return estudiantes.stream()
                .flatMap(s -> s.grades.stream())
                .collect(Collectors.groupingBy(g -> g.subject, Collectors.collectingAndThen(
                        Collectors.averagingDouble(g -> g.score),
                        Double::longValue)));

    }

    public static Student estudianteConMasPromedio(List<Student> estudiantes){
        return estudiantes.stream()
                .collect(Collectors.groupingBy(
                        g -> g,
                        Collectors.averagingDouble(
                                g -> g.grades.stream()
                                        .mapToDouble(e -> e.score)
                                        .average()
                                        .orElse(0)
                        )
                ))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .get()
                .getKey();
    }}

