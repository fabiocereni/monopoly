import java.util.Arrays;
import java.util.Objects;

public class Player {

    private boolean isFree=true;
    private int cntTurnPrision;
    private String playerName;
    private char playerSymbol;
    private double balance;



    private int[] countPropertyColor=new int[ColorCell.values().length];

    private int playerPosition;

    public void setBalance(double balance){
        this.balance=balance;
    }

    public void addProperty(ColorCell coloreBuy){
        countPropertyColor[coloreBuy.ordinal()] += 1;
    }

    public boolean getIsFree() {
        return isFree;
    }

    public void setIsFree(boolean free) {
        isFree = free;
    }

    public int getCntTurnPrision() {
        return cntTurnPrision;
    }

    public Player(String playerName, char playerSymbol) {
        this.playerName = playerName == null || playerName.isBlank() ? "Player idk" : playerName;
        this.playerSymbol = playerSymbol == '0' ? 'A' : playerSymbol;
        this.balance = 0;
        this.playerPosition = 0;
    }
    public void setPlayerPosition(int playerPosition) {
        this.playerPosition = playerPosition;
    }

    public double getBalance() {
        return balance;
    }

    public String showBalance() {
        return "Balance of " + playerName + " is " + getBalance();
    }

    public String getPlayerName() {
        return playerName;
    }

    public char getPlayerSymbol() {
        return playerSymbol;
    }

    public int getPlayerPosition() {
        return playerPosition;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Player player = (Player) o;
        return playerSymbol == player.playerSymbol && Double.compare(balance, player.balance) == 0 && playerPosition == player.playerPosition && Objects.equals(playerName, player.playerName) && Arrays.equals(countPropertyColor, player.countPropertyColor);
    }

    @Override
    public String toString() {
        return "Player{" +
                "playerName='" + playerName + '\'' +
                ", playerSymbol=" + playerSymbol +
                ", balance=" + balance +
                ", playerPosition=" + playerPosition +
                '}';
    }


}
