public class Jail extends Cell{
    public Jail(){
        super("Jail");
    }

    @Override
    protected void action(Player player) {
        return;
    }

    @Override
    public String getDescription() {
        return null;
    }
}
