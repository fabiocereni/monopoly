public class PercentageTax extends Cell{

    public PercentageTax(){
        super("Percentage tax");
    }


    @Override
    protected void action(Player player) {
        player.setBalance(player.getBalance()*0.10*(-1));
    }

    @Override
    public String getDescription() {
        return null;
    }
}
