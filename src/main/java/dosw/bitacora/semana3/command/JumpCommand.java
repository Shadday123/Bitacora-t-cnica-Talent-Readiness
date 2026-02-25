package dosw.bitacora.semana3.command;

public class JumpCommand implements Command{

    private GameCharacter character;

    public JumpCommand(GameCharacter character){
        this.character = character;
    }
    @Override
    public void execute(){
        character.jump();
    }
}
