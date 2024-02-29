public class Player {
    private final String name,symbol;
    private double balance;
    private int positionPlayer=0;


    public String getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public int getPositionPlayer() {return positionPlayer;}
    public Player(String name, String symbol, double initialBalance) {
        this.name = name == null || name.isEmpty() ? "Player idk" : name;
        this.symbol = symbol == null || symbol.isEmpty() ? "S" : symbol;//dobbiamo vedere nella classe partita nessun giocatore stesso simbolo
        this.balance = initialBalance <= 0 ? 2000 : initialBalance;
    }

    //fa transazione se numero positivo allora aggiunge sse negativo toglie
    public boolean setBalance(double amount) {
        if(amount<0 && amount>=this.balance)
            return false;//non ha più soldi
        this.balance += amount;
        return true;
    }

    public void getToString() {
        System.out.println("\nname: " + name + " symbol: " + symbol + " balance: " + balance + " position player: " + positionPlayer);
    }

}