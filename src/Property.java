import java.util.Random;

public class Property extends Cell{

    private Name name;
    private static final int MIN_COST = 50;
    private static final int MAX_COST = 150;

    public Property(Name name){
        this.name=name;
    }

    @Override
    protected int signValueCell() {
        return new Random().nextInt(MIN_COST, MAX_COST + 1) * (-1);
    }

    @Override
    public String getNome() {
        return "" + name;
    }
    @Override
    public String toString() {
        return super.toString()+name.getColore()+name;
    }
}
