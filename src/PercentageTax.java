public class PercentageTax extends Cell implements IAction{
    private static final int PERCENTUAL=10;

    public PercentageTax(){
        super("Percentage tax");
    }

    @Override
    public String getDescription() {
        return null;
    }

    @Override
    public boolean action(Player player, StreamInput input) {
        return Bank.transfer(player,player.getBalance()*PERCENTUAL/100*(-1));
    }
}
