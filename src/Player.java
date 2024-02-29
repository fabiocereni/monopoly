public class Player {
    private final int idPlayer;
    private final String name;
    private final String symbol;
    private double balance;
    private int positionPlayer;
    public Player(String name, String symbol, double balance,int idPlayer) {
        this.idPlayer = idPlayer;
        this.name = name == null || name.isEmpty() ? "Player " + idPlayer : name;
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

    public int getPositionPlayer() {
        return positionPlayer;
    }

    public void setBalance(double balance) {
        this.balance += balance;
    }

    public void getToString() {
        System.out.println("Player " + idPlayer + "\nname: " + name + " symbol: " + symbol + " balance: " + balance + " position player: " + positionPlayer);
    }

}