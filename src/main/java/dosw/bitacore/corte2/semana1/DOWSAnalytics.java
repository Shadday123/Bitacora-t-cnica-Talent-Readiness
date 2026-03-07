package dosw.bitacore.corte2.semana1;

import dosw.bitacora.corte1.semana1.Estudiante;

import java.util.List;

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

    public double calcularPromedio() {
        return estudiantes.stream()
                .flatMap(est -> est.grades.stream())
                .mapToDouble(grade -> grade.score)
                .average()
                .orElse(0);
    }

}