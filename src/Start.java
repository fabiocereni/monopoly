public class Start extends Cell {
    private double prize;

    public Start(double prize){
        super("Start", 0, Color.BLACK);
        this.prize = prize < 0 ? 100 : prize;
    }

    public Start(String name, double toll, Color color, double prize) {
        super(name, toll, color);
        this.prize = prize < 0 ? 100 : prize;
    }

    @Override
    public String showLine(int line) {
        if(line != 2)
            return super.showLine(line);
        String out = "|Ricevi: " + prize;
        out += " ".repeat(23- out.length()) + "|";
        return out;
    }
}
