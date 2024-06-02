public class Unforeseen extends Cell{
    public Unforeseen() {
        super("Imprevisto", 0, Color.BLACK);
    }

    @Override
    public String showLine(int line) {
        if(line != 2)
            return super.showLine(line);

        String out = "|Pesca da imprevisti ";
        return out += " ".repeat(23 - out.length()) + "|";
    }
}
