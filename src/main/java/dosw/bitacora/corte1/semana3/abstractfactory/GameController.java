package dosw.bitacora.corte1.semana3.abstractfactory;

public class GameController {
    private Controller controller;
    private Game game;
    private UI ui;
    public GameController(ConsoleFactory factory){
        this.controller = factory.createController();
        this.game = factory.createGame();
        this.ui = factory.createUI();
    }
    public void run() {
        controller.connect();
        game.start();
        ui.render();
    }
}
