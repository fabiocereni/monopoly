import java.util.Random;

public class Go extends Cell{

    private static final int START_COST = 100;

    protected int signValueCell() {
        return START_COST;
    }

    @Override
    public String getNome() {
        return "Go";
    }

}
