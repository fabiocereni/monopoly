public class Parking extends Cell{

    public Parking() {
        super("Parking",0, Color.BLACK);
    }

    public Parking(String name, double toll, Color color) {
        super(name, toll, color);
    }

    @Override
    public String showLine(int line) {
        if(line != 2)
            return super.showLine(line);
        return  "|" + " ".repeat(22) + "|";
    }
}
