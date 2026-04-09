package dosw.bitacora.corte1.semana3.abstractfactory;

public class Main {
    public static void main(String[] args){
        ConsoleFactory factory;

        factory = new PlaystationFactory();
        GameController psEngine =  new GameController(factory);
        psEngine.run();

        System.out.println("-------");

        factory = new XboxFactory();
        GameController xboxEngine = new GameController(factory);
        xboxEngine.run();
    }
}
