public class GoToJail extends Cell implements Action {

    private static final int POSITION_JAIL = 10;
    public GoToJail() {
        super("GO TO JAIL");
    }

    @Override
    public String getDescription() {
        return "";
    }

    @Override
    public boolean action(Player player, StreamInput input) {
        player.setPlayerPosition(POSITION_JAIL);//cambia con constante
        player.setIsFree(false);
        return true;
    }
}
