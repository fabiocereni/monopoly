import java.util.Random;

public class Go extends Cell{
    private static final int START_AWARE = 100;

    Go(){
        super("Go!");
    }

    @Override
    protected void action(Player player) {
        player.setBalance(START_AWARE);
    }

    @Override
    public String getDescription() {
        return null;
    }
}
