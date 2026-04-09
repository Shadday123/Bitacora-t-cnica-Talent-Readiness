package dosw.bitacora.corte1.semana1;

import java.util.List;

public class Ejercicio3 {

    /**
     * Filtra una lista de usuarios activos, convierte sus nombres a mayúsculas
     * y los ordena alfabéticamente.
     *
     * @param usuarios la lista de usuarios a procesar
     * @return una lista de nombres de usuarios activos en mayúsculas y ordenados
     */
    public List<String> filtrarUsuarios(List<Usuario> usuarios) {
        List<String> usuariosFiltrados = usuarios.stream()
                .filter(e -> e.getActive() == true)
                .map(u -> u.getName().toUpperCase())
                .sorted()
                .toList();

        return usuariosFiltrados;
    }
}
