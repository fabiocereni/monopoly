import java.util.Random;
public class Dice {
    private final int valueMax;

    public Dice(int valueMax) {
        this.valueMax = valueMax <= 0 ? 6 : valueMax;
    }
    public int roll(){
        return new Random().nextInt(1,valueMax + 1);
    }
}