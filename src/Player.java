public class Player {
    private final String name;

    private final char symbol;
    private double balance;
    private int positionPlayer = 0;

    public Player(String name, char symbol, double initialBalance) {
        this.name = name == null || name.isEmpty() ? "Player idk" : name;
        this.symbol = symbol;//aggiungere controllo
        this.balance = initialBalance <= 0 ? 2000 : initialBalance;
    }

    public char getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public int getPositionPlayer() {return positionPlayer;}

    //fa transazione se numero positivo allora aggiunge se negativo toglie
    public boolean setBalance(double amount) {
        if(amount < 0 && amount >= this.balance)
            return false;//non ha più soldi
        this.balance += amount;
        return true;
    }

    public void getToString() {
        System.out.println("\nname: " + name + " symbol: " + symbol + " balance: " + balance + " position player: " + positionPlayer);
    }

}