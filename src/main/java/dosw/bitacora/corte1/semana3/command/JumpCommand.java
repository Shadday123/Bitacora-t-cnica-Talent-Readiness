package dosw.bitacora.corte1.semana3.command;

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
