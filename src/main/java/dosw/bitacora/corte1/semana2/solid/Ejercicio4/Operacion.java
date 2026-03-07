package dosw.bitacora.corte1.semana2.solid.Ejercicio4;

/**
 * La interfaz representa una operación matemática
 * que puede ejecutarse sobre dos valores numéricos.
 */
public interface Operacion {

    /**
     * Ejecuta la operación matemática sobre dos operandos.
     *
     * @param a primer operando
     * @param b segundo operando
     * @return resultado de la operación
     */
    double ejecutar(double a, double b);
}
