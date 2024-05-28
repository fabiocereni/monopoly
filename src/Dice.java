import java.util.Random;

public class Dice {
    private int diceFaces;

    public Dice(int diceFaces) {
        this.diceFaces = diceFaces;
    }

    public int roll(){
        return new Random().nextInt(1,diceFaces + 1 );
    }
}
