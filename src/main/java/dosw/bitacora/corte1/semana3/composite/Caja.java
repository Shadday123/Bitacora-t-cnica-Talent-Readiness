package dosw.bitacora.corte1.semana3.composite;

import java.util.List;

public class Caja implements Objeto{

    private List<Objeto> children;

    @Override
    public double ejecutar() {
        return 0;
    }

    public void añadir(Objeto o){
        children.add(o);
    }
    public void remove(Objeto o){
        children.remove(o);
    }
    public List<Objeto> getChildren(){
        return children;
    }
}
