package dosw.bitacora.semana1;

import java.util.List;

public class Ejercicio3 {
    public List<String> filtrarUsuarios(List<Usuario> usuarios){
        List<String> usuariosFiltrados = usuarios.stream()
                .filter(e -> e.getActive() == true)
                .map(u -> u.getName().toUpperCase())
                .sorted()
                .toList();

        return usuariosFiltrados;
    }
}
