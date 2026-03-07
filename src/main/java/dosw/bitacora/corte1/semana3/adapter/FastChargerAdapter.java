package dosw.bitacora.corte1.semana3.adapter;

public class FastChargerAdapter implements FuelService {
    private FastElectricCharger charger;

    public FastChargerAdapter(FastElectricCharger charger){
        this.charger = charger;
    }
    @Override
    public void supply(int liters) {
        double valorConvertido = convertLitersToWh(liters);
        charger.fastCharge(valorConvertido);
    }

    private double convertLitersToWh(int liters){
        double kiloWats = liters*8.0;
        return kiloWats;
    }
}
