package dosw.bitacora.corte1.semana3.builder;

public class ClassicDollBuilder implements ToyDollBuilder {
    private ToyDoll doll;

    public ClassicDollBuilder() {
        this.doll = new ToyDoll();
    }

    @Override
    public void buildHead() {
        doll.setHead("Cabeza de porcelana con sombrero");
    }

    @Override
    public void buildBody() {
        doll.setBody("Vestido elegante de tela");
    }

    @Override
    public void buildArms() {
        doll.setArms("Brazos suaves con guantes blancos");
    }

    @Override
    public void buildLegs() {
        doll.setLegs("Piernas delicadas con zapatos de charol");
    }

    @Override
    public void addAccessories() {
        doll.setHasAccessories(true);
    }

    public ToyDoll getResult() {
        return doll;
    }
}