package dosw.bitacora.corte1.semana1;

/**
 * Representa un usuario con un nombre y un estado de actividad.
 */
public class Usuario {

    boolean active;
    String name;

    /**
     * Indica si el usuario se encuentra activo.
     *
     * @return {@code true} si el usuario está activo,
     *         {@code false} en caso contrario
     */
    public boolean getActive() {
        return active;
    }

    /**
     * Obtiene el nombre del usuario.
     *
     * @return el nombre del usuario
     */
    public String getName() {
        return name;
    }
}
