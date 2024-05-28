public class Player {
    private static int id_counter = 0;

    private int id;
    private String name;
    private char symbol;
    private double balance;
    private int position;
    private boolean isImprisoned;
    private int roundsImprisoned;

    public Player(String name, char symbol){
        this.id = id_counter++;
        this.name = name;
        this.symbol = symbol;
        this.balance = 0;
        this.position = 0;
        this.isImprisoned = false;
        this.roundsImprisoned = 0;
    }

    public String getName() {
        return name;
    }

    public char getSymbol() {
        return symbol;
    }

    public double getBalance() {
        return balance;
    }

    public int getPosition() {
        return position;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public boolean isImprisoned() {
        return isImprisoned;
    }

    public void setImprisoned(boolean imprisoned) {
        isImprisoned = imprisoned;
    }

    public int getRoundsImprisoned() {
        return roundsImprisoned;
    }

    public void setRoundsImprisoned(int roundsImprisoned) {
        this.roundsImprisoned = roundsImprisoned;
    }
}
