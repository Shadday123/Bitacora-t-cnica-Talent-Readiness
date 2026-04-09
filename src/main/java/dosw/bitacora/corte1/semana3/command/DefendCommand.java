package dosw.bitacora.corte1.semana3.command;

public class DefendCommand implements Command{

    private GameCharacter character;

    public DefendCommand(GameCharacter character){
        this.character = character;
    }
    @Override
    public void execute(){
        character.defend();
    }
}
