package dosw.bitacora.corte1.semana3.builder;

public class ActionDollBuilder implements ToyDollBuilder {
    private ToyDoll doll;

    public ActionDollBuilder() {
        this.doll = new ToyDoll();
    }

    @Override
    public void buildHead() {
        doll.setHead("Cabeza de héroe con casco");
    }

    @Override
    public void buildBody() {
        doll.setBody("Cuerpo musculoso con armadura");
    }

    @Override
    public void buildArms() {
        doll.setArms("Brazos articulados con guantes de combate");
    }

    @Override
    public void buildLegs() {
        doll.setLegs("Piernas fuertes con rodilleras");
    }

    @Override
    public void addAccessories() {
        doll.setHasAccessories(true);
    }

    public ToyDoll getResult() {
        return doll;
    }
}