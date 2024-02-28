import java.util.Random;
public class Dice {
    final int valueMax;

    public Dice(int valueMax) {
        this.valueMax = valueMax <= 0 ? 6 : valueMax;
    }
    //tira il dado e ritorna il valore uscito(1-max)
    public int roll(){
        return (new Random()).nextInt(1,valueMax+1);
    }
}