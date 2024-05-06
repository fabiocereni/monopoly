public class LuxuryTax extends Cell{

    private static final int TAX=-200;

    public LuxuryTax(){
        super("Luxury tax");
    }

    @Override
    protected void action(Player player) {
        player.setBalance(TAX);
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public String getDescription() {
        return "Paga"+ Math.abs(TAX);
    }
}
