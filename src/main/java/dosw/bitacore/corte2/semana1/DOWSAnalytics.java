package dosw.bitacore.corte2.semana1;

import dosw.bitacora.corte1.semana1.Estudiante;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DOWSAnalytics {


    //** ---1 Punto --
    public static List<Student> equiposAzules(List<Student> estudiantes){
        List<Student> equipoAzul = estudiantes.stream()
                .filter(e -> e.team == "AZUL")
                .toList();
        return equipoAzul;
    }

    //** ---2 Punto --
    public static List<String> nombresEstudiantes(List<Student> estudiantes){
        List<String> nombres = estudiantes.stream()
                .map(e -> e.name)
                .sorted()
                .toList();

        return nombres;
    }

    //** ---3 Punto --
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




    //** ---9 Punto --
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



    //** ---4 Punto --
    public static Map<String,Long> estudianteConPromedio(List<Student> estudiantes) {
        return estudiantes.stream()
                .flatMap(s -> s.grades.stream())
                .collect(Collectors.groupingBy(g -> g.subject, Collectors.collectingAndThen(
                        Collectors.averagingDouble(g -> g.score),
                        Double::longValue)));

    }

    //** ---5 Punto --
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
    }

    //** ---6 Punto --
    public static Map<String, Long> materiasReprobadasPorEquipo(List<Student> estudiantes) {
        return estudiantes.stream()
                .collect(Collectors.groupingBy(
                        s -> s.team,
                        Collectors.flatMapping(
                                s -> s.grades.stream()
                                        .filter(g -> !g.passed),
                                Collectors.counting()
                        )
                ));
    }

    //** --7 Punto --

    public static List<Student> estudiantesMasMaterias(List<Student> estudiantes) {
        return estudiantes.stream()
                .collect(Collectors.groupingBy(
                        s -> s,
                        Collectors.flatMapping(
                                g -> g.grades.stream().filter(p -> p.passed),
                                Collectors.counting()
                        )
                ))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<Student, Long>comparingByValue().reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();
    }
}

