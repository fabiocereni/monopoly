import java.util.Random;

public class Property extends Cell{
    private static final int MIN_COST = 50;
    private static final int MAX_COST = 150;

    public Property(Name name){
        super(name);
    }

    @Override
    protected int signValueCell() {
        return new Random().nextInt(MIN_COST, MAX_COST + 1) * (-1);
    }


}
