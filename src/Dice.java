package src;

import java.util.Random;

public class Dice {
    final int valoreMax;

    public Dice(int valoreMax) {
        this.valoreMax = valoreMax <= 0 ? 6 : valoreMax;
    }
    //tira il dado e ritorna il valore uscito(1-max)
    public int roll(){
        return (new Random()).nextInt(1,valoreMax+1);
    }
}