package dosw.bitacora.corte2.semana1;

import java.util.List;

class Student {
    String id;
    String name;
    String team; // "DORADO", "AZUL", "VERDE"
    List<Grade> grades;

    public String getTeam() {
        return team;
    }
}
