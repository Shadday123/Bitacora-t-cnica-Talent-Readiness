package dosw.bitacora.semana3.command;

public class AttackCommand implements Command{

    private GameCharacter character;

    public AttackCommand(GameCharacter character){
        this.character = character;
    }
    @Override
    public void execute(){
        character.attack();
    }
}
