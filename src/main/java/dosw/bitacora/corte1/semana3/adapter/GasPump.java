package dosw.bitacora.corte1.semana3.adapter;

public class GasPump implements FuelService {

    public void supply(int liters){
        System.out.println("Fue recargado con " + liters + " litros");
    }
}
