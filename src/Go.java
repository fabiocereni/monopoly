import java.util.Random;

public class Go extends Cell{

    Go(){
        super(Name.GO);
    }
    private static final int START_COST = 100;

    protected int signValueCell() {
        return START_COST;
    }


}
