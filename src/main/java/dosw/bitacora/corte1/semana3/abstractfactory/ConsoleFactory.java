package dosw.bitacora.corte1.semana3.abstractfactory;

public interface ConsoleFactory {
    Controller createController();
    Game createGame();
    UI createUI();
}
