public class WealthTax extends Cell{
    private double percentage;

    public WealthTax(double percentage) {
        super("Tassa patrimoniale", 0, Color.BLACK);
        this.percentage = percentage < 0 || percentage > 100 ? 10 : percentage;
    }

    public double getToll(Player player) {
        return  player.getBalance() * percentage / 100;
    }

    @Override
    public String showLine(int line) {
        if(line != 2)
            return super.showLine(line);

        String out =  "|Paga " + percentage + "% del patrim.";
        out += " ".repeat(23 - out.length()) + "|";

        return out;
    }
}
