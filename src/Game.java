import java.util.ArrayList;

public class Game {
    private static final int MIN_PLAYER = 4;
    private static final int MIN_WIDTH_HEIGHT_BOARD =11;
    private static final int NUMBER_OF_DICE = 2;
    private static final int MAX_NUMBER_DICE = 6;
    private static final double START_AMOUNT=200;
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

        //continua finche solo 1 player nell'array
        for(int i=0;listPlayer.size()-1 > 1;i++){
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
        board = new Board(MIN_WIDTH_HEIGHT_BOARD, MIN_WIDTH_HEIGHT_BOARD);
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
            bank.transfer(listPlayer.get(i), START_AMOUNT);
            //metto utente nella prima cella
            board.getListCells()[listPlayer.get(i).getPlayerPosition()].addPlayer(listPlayer.get(i));
            System.out.println();
        }

        for (Player tmp : listPlayer) {
            System.out.println(tmp.toString());
        }
    }

    private void showBoard() {
        System.out.print(board.toString());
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
                    System.out.println();
                    showBoard();
                    break;

                default:
                    System.out.println("Not valid, Retry");
            }
        } while(option != 2);

        return lost;
    }

    private boolean movePlayer(Player player, int numberDice) {
        //passa dal via?
        board.getListCells()[player.getPlayerPosition()].removePlayer(player);
        int totalPositionPlayer = player.getPlayerPosition() + numberDice;
        if (totalPositionPlayer > board.getListCells().length)
            new Go().action(player);
        //sposto player
        int currentPositionPlayer = (player.getPlayerPosition() + numberDice) % board.getListCells().length;
        player.setPlayerPosition(currentPositionPlayer);
        board.getListCells()[currentPositionPlayer].addPlayer(player);
        //action se devo farla
        if(board.getListCells()[currentPositionPlayer] instanceof IAction)
            return ((IAction) board.getListCells()[currentPositionPlayer]).action(player,input);
        return true;
    }

    private boolean turn(Player player) {
        int numberDice = 0;
        for (int i = 0; i < listDice.length; i++) {
            numberDice += listDice[i].rollDice();
        }
        System.out.println(player.getPlayerName() + " is rolling the dice and the number is " + numberDice);

        movePlayer(player,numberDice);
        return player.isValidBalance();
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
