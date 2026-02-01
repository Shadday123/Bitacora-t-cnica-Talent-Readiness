package dosw.bitacora.semana1;

public class Transaccion {
    private String id;
    private double amount;
    private boolean approved;

    public Transaccion(String id, double amount, boolean approved){
        this.id = id;
        this.amount = amount;
        this.approved = approved;
    }


    public String getId() {
        return id;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getAmount() {
        return amount;
    }
}
