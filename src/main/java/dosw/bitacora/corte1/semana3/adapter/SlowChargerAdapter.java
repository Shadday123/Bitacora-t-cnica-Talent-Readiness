package dosw.bitacora.corte1.semana3.adapter;

public class SlowChargerAdapter implements FuelService {
    private SlowElectricCharger charger;

    public SlowChargerAdapter(SlowElectricCharger charger){
        this.charger = charger;
    }

    public void supply(int liters){
        double valorConvertido = convertLitersToKWh(liters);
        charger.slowCharge(valorConvertido);
    }

    private double convertLitersToKWh(int liters){
        double kWh = liters * 7.0;
        return kWh;
    }
}
