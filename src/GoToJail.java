public class GoToJail extends Cell implements Action {

    public GoToJail() {
        super("GO TO JAIL");
    }

    @Override
    public String getDescription() {
        return null;
    }

    @Override
    public boolean action(Player player, StreamInput input) {
        player.setPlayerPosition(10);//cambia con constante
        player.setIsFree(false);
        return true;
    }
}
