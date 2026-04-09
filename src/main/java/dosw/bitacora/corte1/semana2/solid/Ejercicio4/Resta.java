package dosw.bitacora.corte1.semana2.solid.Ejercicio4;

/**
 * La clase implementa la interfaz Operacion
 * y representa la operación matemática de resta.
 *
 * Recibe dos valores numéricos y devuelve la diferencia entre ellos.
 * Esta implementación puede registrarse en la Calculadora
 */
public class Resta implements Operacion {

    /**
     * Ejecuta la operación de resta entre dos números.
     *
     * @param a minuendo
     * @param b sustraendo
     * @return resultado de a-b
     */
    @Override
    public double ejecutar(double a, double b) {
        return a - b;
    }
}
