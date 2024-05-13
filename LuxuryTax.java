public class LuxuryTax extends Cell implements Action {

    private static final int TAX=-200;

    public LuxuryTax() {
        super("LUXURY TAX");
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public String getDescription() {
        return "Paga "+ TAX*-1;
    }

    @Override
    public boolean action(Player player, StreamInput input) {
        return Bank.transfer(player,TAX);
    }
}
