public class Probabilities extends Cell{
    public Probabilities() {
        super("Probabilità", 0, Color.BLACK);
    }

    @Override
    public String showLine(int line) {
        if(line != 2)
            return super.showLine(line);

        String out = "|Pesca da probabilità ";
        return out += " ".repeat(23 - out.length()) + "|";
    }
}
