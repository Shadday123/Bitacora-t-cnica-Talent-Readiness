package dosw.bitacora.semana3.abstractfactory;

public class Main {
    public static void main(String[][] args){
        ConsoleFactory factory;

        factory = new PlaystationFactory();
        GameController psEngine =  new GameController(factory);
        psEngine.run();

        System.out.print("-------");

        factory = new XboxFactory();
        GameController xboxEngine = new GameController(factory);
        xboxEngine.run();
    }
}
