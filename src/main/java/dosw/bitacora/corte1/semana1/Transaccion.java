package dosw.bitacora.corte1.semana1;

/**
 * Representa una transacción con un identificador, un monto
 * y un estado de aprobación.
 */
public class Transaccion {

    private String id;
    private double amount;
    private boolean approved;

    /**
     * Crea una nueva transacción con los datos especificados.
     *
     * @param id identificador único de la transacción
     * @param amount monto de la transacción
     * @param approved estado de aprobación de la transacción
     */
    public Transaccion(String id, double amount, boolean approved) {
        this.id = id;
        this.amount = amount;
        this.approved = approved;
    }

    /**
     * Obtiene el identificador de la transacción.
     *
     * @return el id de la transacción
     */
    public String getId() {
        return id;
    }

    /**
     * Indica si la transacción está aprobada.
     *
     * @return {@code true} si la transacción está aprobada,
     *         {@code false} en caso contrario
     */
    public boolean isApproved() {
        return approved;
    }

    /**
     * Obtiene el monto de la transacción.
     *
     * @return el monto de la transacción
     */
    public double getAmount() {
        return amount;
    }
}
