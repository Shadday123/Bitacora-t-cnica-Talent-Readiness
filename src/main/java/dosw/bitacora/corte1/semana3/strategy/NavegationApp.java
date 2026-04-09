package dosw.bitacora.corte1.semana3.strategy;

public class NavegationApp {
    public RouteStrategy routeStrategy;

    public NavegationApp(RouteStrategy routeStrategy){
        this.routeStrategy = routeStrategy;
    }

    public void setRouteStrategy(RouteStrategy routeStrategy) {
        this.routeStrategy = routeStrategy;
    }

    public void startNavegation(){
        routeStrategy.calculateRoute();
        
    }
}
