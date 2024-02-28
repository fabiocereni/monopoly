public class Player {
    private static int id = 0;
    private final String name;
    private final String symbol;
    private double balance;
    private int positionPlayer;
    public Player(String name, String symbol, double balance) {
        id++;
        this.name = name == null || name.isEmpty() ? "Player " + id : name;
        this.symbol = symbol == null || symbol.isEmpty() ? "S" : symbol;
        this.balance = balance <= 0 ? 2000 : balance;
        this.positionPlayer = 0;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public void setBalance(double balance) {
        this.balance += balance;
    }



}