package dosw.bitacora.corte1.semana3.strategy;

public class Main {
    public static void main(String[] args){

        NavegationApp app = new NavegationApp(new FastestRoute());
        app.startNavegation();

        app.setRouteStrategy(new ScenicRoute());
        app.startNavegation();

        app.setRouteStrategy(new CheapestRoute());
        app.startNavegation();
    }
}
