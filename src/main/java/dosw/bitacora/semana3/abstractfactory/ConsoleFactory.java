package dosw.bitacora.semana3.abstractfactory;

public interface ConsoleFactory {
    Controller createController();
    Game createGame();
    UI createUI();
}
