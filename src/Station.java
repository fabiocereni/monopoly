import java.util.Random;

public class Station extends Cell implements IAction{

    private int tool;

    public Station(String name){
        super(name);
        Random random=new Random();
        tool= random.nextInt(MIN_TOOL,MAX_TOOL+1)*(-1);
    }

    @Override
    public boolean action(Player player, StreamInput input) {
       return Bank.transfer(player,tool);
    }

    @Override
    public String getDescription() {
        return "Pay"+tool*-1;
    }


}
