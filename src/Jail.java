import java.util.ArrayList;

public class Jail extends Cell{

    // lista dei player che sono in prigione
    private ArrayList<Player> listPlayerInJail = new ArrayList<>();
    public Jail(){
        super("JAIL");
    }

    @Override
    public String getDescription() {
        return null;
    }

}
