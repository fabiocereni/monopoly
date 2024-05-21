import java.util.ArrayList;

public class Game {
    private static final int MIN_PLAYER = 4;
    private static final int MIN_WIDTH_HEIGHT_BOARD =11;
    private static final int NUMBER_OF_DICE = 2; // 2
    private static final int MAX_NUMBER_DICE = 6; //6
    private static final double START_AMOUNT=2000;
    private static final double PRISION_FEE=50;

    private Bank bank = new Bank();
    private StreamInput input = new StreamInput();
    private Board board;
    private Dice dice;

    private ArrayList<Player> listPlayer=new ArrayList<>();
    private Dice[] listDice;
    public void startGame() {

        createBoard();
        createDice();
        System.out.println();
        createPlayers();
        System.out.println();
        showBoard();
        System.out.println();

        //continua finchè solo 1 player nell'array
        for(int i=0;listPlayer.size() > 1;i++){
            if(i==listPlayer.size())//se arriva al ultimo player lo faccio tornare al primo
                i=0;
            if(menu(listPlayer.get(i))) {
                System.out.println("Player" + listPlayer.get(i).getPlayerName() + "eliminato!");
                listPlayer.remove(i);
            }
        }
        System.out.println("Il player" + listPlayer.get(0).getPlayerName() + "Ha vinto");
    }

    private void createBoard() {
//      int width = input.ValidInput(0, "Insert the width of the board: ", MIN_WIDTH_HEIGHT_BOARD);
//      int height = input.ValidInput(0, "Insert the height of the board: ", MIN_WIDTH_HEIGHT_BOARD);
//      board = new Board(width, height);
        board = new Board();
    }

    private void createDice() {
//      int maxValueDice = input.ValidInput(0, "Insert the max number of the dice: ", MIN_NUMBER_DICE);
//      dice = new Dice(maxValueDice);
        listDice = new Dice[NUMBER_OF_DICE];
        for (int i = 0; i < listDice.length; i++) {
            listDice[i] = new Dice(MAX_NUMBER_DICE);
        }
    }

    private void createPlayers() {
        boolean isValidPlayer = false;
//      int numberPlayer = input.ValidInput(0, "insert number of players: ", MIN_PLAYER);
//      listPlayers = new Player[numberPlayer];

        for (int i = 0; i < MIN_PLAYER; i++) {
            String name = "";
            char symbol;
            System.out.println("Player " + (i + 1));
            name = input.getString("Insert name: ");
            do {
                symbol = input.getString("Insert symbol: ").charAt(0);
                isValidPlayer = isUniqSymbol(symbol);
            } while (isValidPlayer);
            listPlayer.add(new Player(name,symbol));
            Bank.transfer(listPlayer.get(i), START_AMOUNT);
            //metto utente nella prima cella
            board.getListCell().get(listPlayer.get(i).getPlayerPosition()).addPlayer(listPlayer.get(i));
            System.out.println();
        }

        for (Player tmp : listPlayer) {
            System.out.println(tmp.toString());
        }
    }

    private void showBoard() {
        System.out.print(board);
    }

    private boolean menu(Player player) {
        boolean lost = false;
        int option = 0;

        do {
            System.out.println(player.getPlayerName() + "'S TURN");
            System.out.println("Menu game: ");
            System.out.println("1 - show tha balance of current player");
            System.out.println("2 - dice roll and move current player");
            option = input.getInt("Insert your option: ");

            switch (option) {
                case 1:
                    System.out.println(player.showBalance());
                    System.out.println();
                    break;

                case 2:
                    lost = !turn(player);
                    System.out.println("\nBANCA -> " + bank.getBalance());
                    showBoard();
                    break;

                default:
                    System.out.println("Not valid, Retry");
            }
        } while(option != 2);

        return lost;
    }

    private boolean movePlayer(Player player, int numberDice) {
        //è in prigone?
        if(!player.getIsFree()){
            if(player.getCntTurnPrision()>3)
                return Bank.transfer(player,PRISION_FEE);
            Dice prisonDice = new Dice(NUMBER_OF_DICE);
            int firstNumber = prisonDice.rollDice();
            int secondNumber = prisonDice.rollDice();
            if(secondNumber==firstNumber){//è libero
                player.setIsFree(true);
                return movePlayer(player,firstNumber + secondNumber);
            }//non libero
            return true;
        }
        //passa dal via?
        board.getListCell().get(player.getPlayerPosition()).removePlayer(player);
        int totalPositionPlayer = player.getPlayerPosition() + numberDice;
        if (totalPositionPlayer > board.getListCell().size())
            new Go().action(player, input);
        //sposto player
        int currentPositionPlayer = (player.getPlayerPosition() + numberDice) % board.getListCell().size();
        player.setPlayerPosition(currentPositionPlayer);
        board.getListCell().get(currentPositionPlayer).addPlayer(player);
        //action se devo farla
        if(board.getListCell().get(currentPositionPlayer) instanceof Action)
            return ((Action) board.getListCell().get(currentPositionPlayer)).action(player, input);
        return true;
    }
    private boolean turn(Player player) {
        int numberDice = 0;
        for (int i = 0; i < listDice.length; i++) {
            numberDice += listDice[i].rollDice();
        }
        System.out.println(player.getPlayerName() + " is rolling the dice and the number is " + numberDice);

        return movePlayer(player,numberDice);
    }

    private boolean isUniqSymbol(char symbol) {
        for (Player playerTmp : listPlayer) {
            if (playerTmp == null)
                return false;
            if (playerTmp.getPlayerSymbol() == symbol) {
                System.out.println("There are two player with the same symbol");
                System.out.println();
                return true;
            }
        }
        return false;
    }
}
