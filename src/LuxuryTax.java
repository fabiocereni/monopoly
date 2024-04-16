public class LuxuryTax extends Cell{
    @Override
    protected int signValueCell() {
        return -200;
    }

    @Override
    public String getNome() {
        return "LuxuryTax";
    }
}
