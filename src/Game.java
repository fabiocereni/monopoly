public class Game {

    private Player[] listPlayers;
    private Dice dice;
    private Table table;
    private Bank bank = new Bank();
    private StreamInput input = new StreamInput();
    static final int INITIAL_MONEY = 2000;

    public int numberOfPlayer() {
        return input.inputIntMin("Insert number of player: ",0);
    }

    public Player addSinglePlayer() {
        String name = input.inputStr("Insert your name: ");
        char symbol = input.inputStr("Insert your symbol: ").charAt(0);
        Player newPlayer = new Player(name, symbol);
        System.out.println(bank.transfer(newPlayer,INITIAL_MONEY) ? bank.showTransfer(newPlayer, INITIAL_MONEY) : "Failed!");
        return newPlayer;
    }

    public void addPlayerInGame(Player[] listPlayers, int nPlayers) {
        this.listPlayers = new Player[listPlayers.length];
        for (int i = 0; i < this.listPlayers.length; i++) {
            this.listPlayers[i] = listPlayers[i];
            System.out.println("Player " + this.listPlayers[i].getName() + " has been added");
        }
    }

    public void generateDice() {
        dice = new Dice(input.inputIntMin("Insert number max of the dice: ",1));
    }

    public void printListOfPlayerInGame() {
        System.out.println("List of player in game: ");
        for (int i = 0; i < listPlayers.length; i++) {
            listPlayers[i].getToString();
        }
    }

    public void showMenu(Player player) {
        input.showMenu(player, dice);
    }


}
