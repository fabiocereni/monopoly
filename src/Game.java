public class Game {

    private Player[] listPlayers;
    private Dice dice;
    private Table table = new Table(30); //Da risolvere problema dimensione (CREAZIONE METODO CHE CALCOLA DIMENSIONE)
    private Bank bank = new Bank();
    private StreamInput input = new StreamInput();
    static final int INITIAL_MONEY = 2000;

    public int numberOfPlayer() {
        return input.inputIntMin("Insert number of player: ",2);
    }

    public void addPlayer(int numberPlayer) {
        String name;
        char symbol;
        listPlayers = new Player[numberPlayer];
        for(int i = 0; i < numberPlayer; i++){
             name = input.inputStr("Insert your name: ");
             do{
                 symbol = input.inputStr("Insert your symbol: ").charAt(0);
                 if(isUniqSymbol(symbol))
                     System.out.println("Error! The symbol has been taken. ");
             }while(isUniqSymbol(symbol));
            this.listPlayers[i] = new Player(name, symbol);
            bank.transfer(listPlayers[i], INITIAL_MONEY);
            System.out.println("Player " + this.listPlayers[i].getName() + " has been added");
        }

    }

    public boolean isUniqSymbol(char symbolSrc){
        for(Player playerSrc : listPlayers){
            if(playerSrc == null)
                break;
            if(playerSrc.getSymbol() == symbolSrc)
                return true;
        }
        return false;
    }

    /*
    public void generateDice() {
        dice = new Dice(input.inputIntMin("Insert number max of the dice: ",1));
    }
    */

    public void generateDice() {
        dice = new Dice(6);
    }

    public int rollDice() {
        return dice.roll();
    }

    public void printListOfPlayerInGame() {
        System.out.println("List of player in game: ");
        for (Player listPlayer : listPlayers) {
            listPlayer.getToString();
        }
    }

    public void showTable(Player[] listPlayers) {
        table.tableGenerator(5,5, listPlayers);
    }

    public int showMenu(int index) {
        return input.showMenu(listPlayers[index], dice);
    }

    public Player[] getListPlayers() {
        return listPlayers;
    }

}
