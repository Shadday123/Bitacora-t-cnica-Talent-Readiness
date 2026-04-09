package dosw.bitacora.corte1.semana2.solid.Ejercicio4;

import java.util.HashMap;
import java.util.Map;

/**
 * La clase {@code Calculadora} actúa como un contenedor de operaciones matemáticas
 * que pueden registrarse dinámicamente y ejecutarse por nombre.
 */
public class Calculadora {

    /**
     * Mapa que almacena las operaciones registradas.
     * La clave es el nombre de la operación y el valor es la implementación
     * de la interfaz {@link Operacion}.
     */
    private Map<String, Operacion> operaciones = new HashMap<>();

    /**
     * Registra una nueva operación en la calculadora.
     * @param nombre nombre con el que se identificará la operación
     * @param op implementación de la operación a registrar
     */
    public void registrar(String nombre, Operacion op) {
        operaciones.put(nombre, op);
    }

    /**
     * Ejecuta una operación previamente registrada.
     *
     * @param nombre nombre de la operación a ejecutar
     * @param a primer operando
     * @param b segundo operando
     * @return resultado de la operación
     */
    public double calcular(String nombre, double a, double b) {
        return operaciones.get(nombre).ejecutar(a, b);
    }
}
