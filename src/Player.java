public class Player {
    private static int id = 0;
    private final String name;
    private final String symbol;
    private double balance;
    private int positionPlayer;
    public Player(String name, String symbol, double balance) {
        id++;
        this.name = name.isEmpty() ? "Player " + id : name;
        this.symbol = symbol.isEmpty() ? "S" : symbol;
        this.balance = balance <= 0 ? Bank.setPlayerBalance() : balance;
        this.positionPlayer = 0;
    }

    /**
     * Serve per visualizzare nel tabellone il simbolo del player
     */
    public String getSymbol() {
        return symbol;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}