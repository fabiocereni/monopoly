public class Player {
    private final String name;
    private final char symbol;
    private double balance=0;
    private int positionPlayer = 0;

    public Player(String name, char symbol) {
        this.name = name == null || name.isEmpty() ? "Player idk" : name;
        this.symbol = symbol;//aggiungere controllo
    }

    public char getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public void setPositionPlayer(int positionPlayer) {
        this.positionPlayer += positionPlayer;
    }

    public int getPositionPlayer() {return positionPlayer;}

    //fa transazione se numero positivo allora aggiunge se negativo toglie
    public boolean setBalance(double amount) {
        if(amount < 0 && amount >= this.balance)
            return false;
        this.balance += amount;
        return true;
    }

    public void getToString() {
        System.out.println("name: " + name + " symbol: " + symbol + " balance: " + balance + " position player: " + positionPlayer);
    }

    public double getBalance() {
        return balance;
    }

}