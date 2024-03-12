public class Player {

    private String playerName;
    private char playerSymbol;
    private double balance;
    private int playerPosition;

    public Player(String playerName, char playerSymbol) {
        this.playerName = playerName == null || playerName.isBlank() ? "Player idk" : playerName;
        this.playerSymbol = playerSymbol == '0' ? 'A' : playerSymbol;
        this.balance = 0;
        this.playerPosition = 0;
    }

    public void setBalance(double amount) {
        balance += amount;
        if (isValidBalance()) {
            System.out.println("Player lost");
            return;
        } else if (amount < 0) {
            System.out.println("Withdraw " + (-1) * amount + "fr to " + playerName);
            return;
        }
        System.out.println(playerName + " received " + amount + "fr from bank");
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


//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (o == null || getClass() != o.getClass()) return false;
//        Player player = (Player) o;
//        return playerSymbol == player.playerSymbol;
//    }

}
