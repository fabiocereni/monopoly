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
        listPlayers=new Player[numberPlayer];
        for(int i=0;i<numberPlayer;i++){
             name = input.inputStr("Insert your name: ");
             do{
                 symbol = input.inputStr("Insert your symbol: ").charAt(0);
                 if(!isUniqSimbol(symbol))
                     System.out.println("Error! The symbol has been taken. ");
             }while(!isUniqSimbol(symbol));
            this.listPlayers[i]=new Player(name, symbol);
            bank.transfer(listPlayers[i],INITIAL_MONEY);
            //System.out.println(bank.transfer(newPlayer,INITIAL_MONEY) ? bank.showTransfer(newPlayer, INITIAL_MONEY) : "Failed!");
            System.out.println("Player " + this.listPlayers[i].getName() + " has been added");
        }

    }

    public boolean isUniqSimbol(char symbolSrc){
        for(Player playerSrc : listPlayers){
            if(playerSrc==null)
                break;
            if(playerSrc.getSymbol()==symbolSrc)
                return false;
        }
        return true;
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

    public void showMenu(int index) {
        table.tableGenerator(5,5);
        input.showMenu(listPlayers[index], dice);
    }


}
