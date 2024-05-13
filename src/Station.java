import java.util.Random;

public class Station extends Cell implements Action {

    private int stationCost;

    public Station(String nameCell) {
        super(nameCell);
        stationCost = new Random().nextInt(MIN_TOOL, MAX_TOOL + 1) * (-1);
    }

    @Override
    public boolean action(Player player, StreamInput input) {
       return Bank.transfer(player,stationCost);
    }

    public int getStationCost() {
        return stationCost;
    }

    @Override
    public String getDescription() {
        return "Pay " + stationCost * -1;
    }


}
