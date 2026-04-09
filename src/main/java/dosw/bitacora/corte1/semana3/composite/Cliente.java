package dosw.bitacora.corte1.semana3.composite;

import java.util.List;

public class Cliente {
    Objeto objeto;
    double precio = 0;

    public void ejecutar() {
        if (objeto instanceof Caja){
            List<Objeto> children = ((Caja) objeto).getChildren();
            for (Objeto c: children){
                if (c instanceof Caja){
                    this.objeto = c;
                    ejecutar();
                }
                else{
                    precio += c.ejecutar();
                }
            }
        }
        else{
            precio += objeto.ejecutar();
        }
    }
}
