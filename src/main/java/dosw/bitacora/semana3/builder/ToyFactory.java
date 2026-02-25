package dosw.bitacora.semana3.builder;

public class ToyFactory {
    private ToyDollBuilder builder;

    public void constructDoll(ToyDollBuilder builder){
        builder.addAccessories();
        builder.buildArms();
        builder.buildBody();
        builder.buildHead();
        builder.buildLegs();
    }

}
