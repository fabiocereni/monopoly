public class Jail extends Cell{

    public Jail(){
        super("Prigione", 0, Color.BLACK);
    }

    public Jail(String name, double toll, Color color) {
        super(name, toll, color);
    }

    @Override
    public String showLine(int line) {
        if(line != 2)
            return super.showLine(line);
        return  "|" + " ".repeat(22) + "|";
    }
}
