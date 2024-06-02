public class GoToJail extends Cell{
    private int jailPosition;

    public GoToJail(int jailPosition) {
        super("Vai in prigione", 0, Color.BLACK);
        this.jailPosition = jailPosition;
    }

    public GoToJail(String name, double toll, Color color, int jailPosition) {
        super(name, toll, color);
        this.jailPosition = jailPosition;
    }

    @Override
    public String showLine(int line) {
        if(line != 2)
            return super.showLine(line);
        return  "|" + " ".repeat(22) + "|";
    }
}
