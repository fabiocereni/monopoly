public class LuxuryTax extends Cell implements IAction{

    private static final int TAX=-200;

    public LuxuryTax(){
        super("Luxury tax");
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public String getDescription() {
        return "Paga"+ Math.abs(TAX);
    }

    @Override
    public boolean action(Player player, StreamInput input) {
        return Bank.transfer(player,TAX);
    }
}
