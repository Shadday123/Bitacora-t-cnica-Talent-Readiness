package dosw.bitacora.corte1.semana3.abstractfactory;

public class PlaystationFactory implements ConsoleFactory {

    @Override
    public Controller createController() {
        return new PlaystationController();
    }

    @Override
    public Game createGame() {
        return new PlaystationGame();
    }

    @Override
    public UI createUI() {
        return new PlaystationUI();
    }
}
