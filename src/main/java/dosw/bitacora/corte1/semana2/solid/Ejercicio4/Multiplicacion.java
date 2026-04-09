package dosw.bitacora.corte1.semana2.solid.Ejercicio4;


/**
 * La clase implementa la interfaz Operacion
 * y representa la operación matemática de suma.
 *
 * Recibe dos valores numéricos y devuelve la multiplicación entre ellos.
 * Esta implementación puede registrarse en la Calculadora
 */
public class Multiplicacion implements Operacion {


    /**
     * Ejecuta la operación de multiplicación entre dos números.
     *
     * @param a minuendo
     * @param b sustraendo
     * @return resultado de a-b
     */
    public double ejecutar(double a, double b) {
        return a * b;
    }
}