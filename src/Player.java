public class Player {

    private String playerName;
    private char playerSymbol;
    private double balance;

    private int[] countPropertyColor=new int[ColorCell.values().length];

    //private int playerPosition;

    public void setBalance(double balance){
        this.balance=balance;
    }

    private void addProperty(ColorCell coloreBuy){
        countPropertyColor[coloreBuy.ordinal()]++;
    }

    public void transfer(double payment){
        Bank.transfer(this,payment);
    }

    public void transfer(Player playerRicever,double payment){
        Bank.trasfer(this,playerRicever,payment);
    }

    public Player(String playerName, char playerSymbol) {
        this.playerName = playerName == null || playerName.isBlank() ? "Player idk" : playerName;
        this.playerSymbol = playerSymbol == '0' ? 'A' : playerSymbol;
        this.balance = 0;
        this.playerPosition = 0;
    }


    public boolean isValidBalance() {
        return !(balance > 0);
    }

    public void setPlayerPosition(int playerPosition) {
        this.playerPosition = playerPosition;
    }

    public double getBalance() {
        return balance;
    }

    public String showBalance() {
        return "Balance of " + playerName + " is " + balance;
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
    public String toString() {
        return "Player{" +
                "playerName='" + playerName + '\'' +
                ", playerSymbol=" + playerSymbol +
                ", balance=" + balance +
                ", playerPosition=" + playerPosition +
                '}';
    }


}
