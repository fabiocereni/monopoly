import java.util.Random;

public class Station extends Cell{
    private int tool;

    public Station(String name){
        super(name);
        Random random=new Random();
        tool= random.nextInt(MIN_TOOL,MAX_TOOL+1)*(-1);
    }

    @Override
    protected void action(Player player) {
        player.setBalance(tool);
    }

    @Override
    public String getDescription() {
        return "Pay"+tool;
    }
}
