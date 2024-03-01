public class Game {

    Player[] listPlayers;
    Dice dice;
    Table table;
    Bank bank=new Bank();
    StreamInput input = new StreamInput();
    static final int INITIAL_MONEY=2000;

    public int numberOfPlayer() {
        int numberOfPlayer = input.inputInt("Insert number of player: ");
        return numberOfPlayer;
    }

    public Player addSinglePlayer() {
        String name = input.inputStr("Insert your name: ");
        char symbol = input.inputChar("Insert your symbol: ");
        Player newPlayer= new Player(name, symbol);
        bank.transfer(newPlayer,INITIAL_MONEY);
        return newPlayer;
    }

    public void addPlayerInGame(Player[] listPlayers) {
        this.listPlayers = new Player[listPlayers.length];
        for (int i = 0; i < this.listPlayers.length; i++) {
            this.listPlayers[i] = listPlayers[i];
            System.out.println("Player " + this.listPlayers[i].getName() + " has been added");
        }
    }

    public void generateDice() {
        dice = new Dice(input.inputInt("Insert number max of the dice: "));
        input.cleanScanner();
    }

    public void printListOfPlayerInGame() {
        System.out.println("List of player in game: ");
        for (int i = 0; i < listPlayers.length; i++) {
            listPlayers[i].getToString();
        }
    }


}
