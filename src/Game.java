import java.io.IOException;
import java.util.*;
import java.io.FileInputStream;
import java.io.FileNotFoundException;


public class Game {
    //GAME SETTINGS
    private static final double BANK_STARTING_ASSETS = 1000000; // 1 000 000 CHF
    private static final double PLAYER_STARTING_ASSETS = 2000; // 2 000 CHF
    private static final int MAX_PLAYERS = 4;//4
    private static final int MAX_DICE = 2;//2
    private static final int DICE_FACES = 6;//6
    private static final int BOARD_DIMENSION = 11; // 11x11

    private Bank bank;
    private List<Player> players;
    private List<Player> losers;
    private Board board;
    private ArrayList<Dice> dice;
    private List<Card> probabilitiesDeck;
    private List<Card> unforeseenDeck;

    private InputHandler inputHandler = new InputHandler();


    public Game(){
        bank = new Bank(BANK_STARTING_ASSETS);
        players = new ArrayList<>(MAX_PLAYERS);
        losers = new ArrayList<>();
        board = new Board();
        dice = new ArrayList<>(MAX_DICE);
        probabilitiesDeck = new ArrayList<>();
        unforeseenDeck = new ArrayList<>();
    }

    public void start(){
        this.loadPlayers();
        this.loadDecks();
        board.loadBoard(BOARD_DIMENSION, players);
        this.diceGenerator();

        this.roundsManager();
    }

    private void loadPlayers(){
        int counter = 1;

        List<Character> symbols = new LinkedList<>();
        for (int i = 0; i < MAX_PLAYERS; i++) {
            String name = inputHandler.playerName(counter);
            char symbol =  inputHandler.playerSymbol(name);
            while(this.containsSymbol(symbols, symbol)){
                System.out.println("> Mi dispiace " + name + ", ma sembra che il simbolo '" + symbol + "' sia già stato usato!");
                symbol =  inputHandler.playerSymbol(name);
            }
            symbols.add(symbol);

            players.add(new Player(name, symbol));
            bank.send(players.get(i), PLAYER_STARTING_ASSETS);

            counter++;
        }

    }

    private void loadDecks(){
        try (FileInputStream file = new FileInputStream("Probabilita.txt");
             Scanner scanner = new Scanner(file)) {

            while(scanner.hasNextLine()){
                probabilitiesDeck.add(new Card(scanner.nextLine()));
            }

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e){
            e.printStackTrace();
        }

        try (FileInputStream file = new FileInputStream("Imprevisti.txt");
             Scanner scanner = new Scanner(file)) {

            while(scanner.hasNextLine()){
                unforeseenDeck.add(new Card(scanner.nextLine()));
            }

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e){
            e.printStackTrace();
        }

        Collections.shuffle(probabilitiesDeck);
        Collections.shuffle(unforeseenDeck);
    }

    private boolean containsSymbol(List<Character> symbols, char symbol) {
        for (Character c : symbols) {
            if(c == symbol)
                return true;
        }
        return false;
    }

    private void diceGenerator(){
        for (int i = 0; i < MAX_DICE; i++) {
            dice.add(new Dice(DICE_FACES));
        }
    }

    private void roundsManager(){
        int currentPlayer = 0;

        do{
            Player current = players.get(currentPlayer);
            this.playerRound(current);//<------------GESTIONE TURNO DEL GIOCATORE

            currentPlayer = nextPlayer(currentPlayer);

            int winner = checkForWinner();
            if(winner >= 0) {
                this.finish(winner);
                break;
            }
        }while(true);
    }

    private void playerRound(Player currentPlayer){
        if(currentPlayer == null)
            return;

        if(currentPlayer.isImprisoned()){
            jailRound(currentPlayer);
            return;
        }

        System.out.print(board);
        System.out.println("> BANK ASSETS: " + bank.getBankAssets() + " CHF");
        this.showMenu(currentPlayer);


        boolean repeat = true;//<-----DA MODIFICARE, CICLO INFINITO
        do {
            int choice = inputHandler.askPlayerChoice();
            switch (choice) {
                case 1:
                    System.out.println("> Patrimonio: " + currentPlayer.getBalance() + " CHF\n");
                    break;

                case 2:
                    int jumps = 0;
                    for (Integer result : rollDice()) {
                        jumps += result;
                    }
                    this.move(currentPlayer, jumps);
                    repeat = false;
                    break;

                default:
                    System.out.println("> Input invalido!");
            }
        }while(repeat);

        //RICHIAMO IL TABELLONE CHE VALUTERA' L'AZIONE DA ESEGUIRE
        int jumps = board.cellAction(currentPlayer, bank, probabilitiesDeck, unforeseenDeck);
        if(jumps > 0)
            this.move(currentPlayer, jumps);

        System.out.println("\n> Sei finito su:");
        System.out.println(board.showCurrentCell(currentPlayer.getPosition()));
        boolean clearInput = this.buildingPropertiesManager(currentPlayer);
        System.out.println("|Premere invio per passare il turno ...");

        this.stillInGame(currentPlayer);
        if(!clearInput)
            inputHandler.askForInput(true);
        else
            inputHandler.askForInput(false);
    }

    private void jailRound(Player currentPlayer){
        int round = currentPlayer.getRoundsImprisoned();
        currentPlayer.setRoundsImprisoned(round + 1);
        System.out.println("|~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~TURNO " + (round + 1) + " IN PRIGIONE DI " + currentPlayer.getName().toUpperCase() + "~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~|");
        System.out.println("> Patrimonio: " + currentPlayer.getBalance());

        if(round < 3) {
            System.out.println("|Premere invio per lanciare i dadi:");
            inputHandler.askForInput(false);

            List<Integer> diceResult = rollDice();
            int exitValue = diceResult.get(0);
            for (Integer number : diceResult) {
                if (number != exitValue) {
                    System.out.println("|Premere invio per passare il turno ...");
                    inputHandler.askForInput(false);
                    return;
                }
            }

            System.out.println("> Sei libero!");
            currentPlayer.setImprisoned(false);
            currentPlayer.setRoundsImprisoned(0);

            this.move(currentPlayer, exitValue * MAX_DICE);
            board.cellAction(currentPlayer, bank, probabilitiesDeck, unforeseenDeck);

            System.out.println("|Premere invio per passare il turno ...");
            inputHandler.askForInput(false);
        }
        else{
            System.out.println("|Premere invio per pagare 50 CHF di cauzione:");
            inputHandler.askForInput(false);
            bank.receive(currentPlayer, 50);
            currentPlayer.setImprisoned(false);
            currentPlayer.setRoundsImprisoned(0);
        }
    }

    private boolean buildingPropertiesManager(Player player){
        Cell currentCell = board.getCell(player.getPosition());
        if(currentCell instanceof BuildingProperty bp){
            if(bp.getOwner() == null){
                System.out.println("|Vuoi comprare la proprietà a " + bp.getPropertyPrice() + " CHF?\t(patrimonio: " + player.getBalance() + " CHF)");
                if(!inputHandler.askDualChoice()) {
                    bank.receive(player, bp.getToll());
                    return true;
                }
                if(player.getBalance() < bp.getPropertyPrice()) {
                    System.out.println("> Non hai abbastanza soldi (patrimonio: " + player.getBalance() + " CHF, costo operazione -> " + bp.getPropertyPrice() + " CHF)");
                    bank.receive(player, bp.getToll());
                    return true;
                }

                bank.receive(player, bp.getPropertyPrice());
                bp.setOwner(player);
                return true;
            }

            if(bp.getOwner() == player && board.allColorOwner(player, bp.getColor())){
                //chiedo se vuole costruire case o albergi
                System.out.println("|Vuoi costruire sulla proprietà " + bp.getPropertyPrice() + " CHF?\t(patrimonio:" + player.getBalance() + " CHF)");
                if(!inputHandler.askDualChoice())
                    return true;
                if(bp.getHouses() < 4) {
                    int choice;
                    do {
                        System.out.println("|Quante case vuoi costruire ? (costo di una casa: " + bp.getHousePrice() + " CHF)");
                        choice = inputHandler.askInt(1, 4 - bp.getHouses());
                        if(player.getBalance() < bp.getHousePrice() * choice)
                            System.out.println("> Non hai abbastanza soldi (patrimonio: " + player.getBalance() + "CHF , costo operazione -> " + (bp.getHousePrice() * choice) + " CHF)");

                    }while(player.getBalance() < bp.getHousePrice() * choice);

                    bank.receive(player, bp.getHousePrice() * choice);
                    for (int i = 0; i < choice; i++) {
                        bp.addHouse();
                    }
                    return true;
                }
                System.out.println("|Hai già 4 case, vuoi demolirle per costruire un hotel? (costo di un hotel: " + bp.getHotelPrice() + " CHF)");
                if(inputHandler.askDualChoice()){
                    if(player.getBalance() < bp.getHotelPrice())
                        System.out.println("> Non hai abbastanza soldi (patrimonio: " + player.getBalance() + " CHF, costo operazione -> " + bp.getHotelPrice() + " CHF)");
                    bank.receive(player, bp.getHotelPrice());
                    bp.removeAllHouses();
                    bp.addHotel();
                    return true;
                }
            }
        }
        return false;
    }

    private List<Integer> rollDice(){
        List<Integer> out = new ArrayList<>();
        int jumps = 0;
        int count = 1;
        for (Dice dice : dice) {
            out.add(dice.roll());

            System.out.println("> Lancio " + count + "° dado: " + out.get(count - 1));
            count++;
        }

        return  out;
    }

    private void move(Player currentPlayer, int jumps){
        int nCells = BOARD_DIMENSION * 2 + (BOARD_DIMENSION - 2) * 2;
        int oldPosition = currentPlayer.getPosition();
        int newPosition = oldPosition + jumps;

        if(newPosition > nCells - 1){
            newPosition = newPosition - nCells;
            bank.send(currentPlayer, 100); // DA CAPIRE COME FARE IN MODO DA PRENDERE IL VALORE DALLA CELLA E NON INSERIRLO A MANO
        }

        currentPlayer.setPosition(newPosition);
        board.movePlayer(currentPlayer, oldPosition);
    }

    private int nextPlayer(int currentPlayer){
        return currentPlayer == players.size() - 1 ? 0 : currentPlayer + 1;
    }

    private int checkForWinner(){
        if(losers.size() == players.size() - 1){
            for (Player player : players) {
                if(player != null)
                    return players.indexOf(player);
            }
        }

        return -1;
    }

    public void finish(int winner){
        System.out.println("|Complimenti " + players.get(winner).getName() + " hai vinto! (patrimonio: " + players.get(winner).getBalance() + ")");
        inputHandler.close();
    }

    private boolean stillInGame(Player currentPlayer){
        if(currentPlayer.getBalance() <= 0){
            System.out.println("|" + currentPlayer.getName() + " è andato in bancarotta!");
            board.cleanProperties(currentPlayer);
            board.removePlayer(currentPlayer);
            losers.add(currentPlayer);
            players.set(players.indexOf(currentPlayer), null);
            return false;
        }
        return true;
    }

    private void showMenu(Player currentPlayer){
        System.out.println("|~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~TURNO DI " + currentPlayer.getName().toUpperCase() + "~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~|");
        System.out.println("""
                | Seleziona
                | 1.~> Visualizza patrimonio;
                | 2.~~> Tira i dadi.
                """);
    }
}
