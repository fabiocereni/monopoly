public class Game {

    Player[] listPlayers;
    Dice dice;
    Table table;
    Bank bank;
    StreamInput input = new StreamInput();

    public int numberOfPlayer() {
        int numberOfPlayer = input.inputInt("Insert number of player: ");
        input.cleanScanner();
        return numberOfPlayer;
    }

    public Player addSinglePlayer() {
        String name = input.inputStr("Insert your name: ");
        char symbol = input.inputStr("Insert your symbol: ").charAt(0);
        return new Player(name, symbol, bank.setStartBalance());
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

    public void generateBank() {
        bank = new Bank();
    }


    public void printListOfPlayerInGame() {
        System.out.println("List of player in game: ");
        for (int i = 0; i < listPlayers.length; i++) {
            listPlayers[i].getToString();
        }
    }


}
