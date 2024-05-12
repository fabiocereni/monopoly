import java.util.Random;

public class Go extends Cell implements Action {
    private static final int START_AWARE = 100;

    Go(){
        super("G0");
    }

    @Override
    public String getDescription() {
        return "Receive " + START_AWARE;
    }

    @Override
    public boolean action(Player player, StreamInput input) {
        if (player == null)
            return false;
        player.setBalance(START_AWARE);
        return true;
    }
}
