public class Game {
    private static final int MIN_PLAYER = 4;

    private static final int MIN_WIDTH_HEIGHT_BOARD = 9;
    private static final int NUMBER_OF_DICE = 2;
    private static final int MAX_NUMBER_DICE = 6;
    private static final double START_AMOUNT=200;
    private Bank bank = new Bank();
    private StreamInput input = new StreamInput();
    private Board board;
    private Dice dice;
    private Player[] listPlayers;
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
        for(int i=0;listPlayers.length-1 > 1;i++){
            if(i==listPlayers.length)//se arriva al ultimo player lo faccio tornare al primo
                i=0;
            if(menu(listPlayers[i])){
                System.out.println("Player"+listPlayers[i].getPlayerName()+"eliminato!");
                listPlayers[i]=null;
                //creo newArray
                Player[] newArray=new Player[listPlayers.length - 1];
                int posAdd=0;
                for(int j=0;j<listPlayers.length;j++){//copio player validi
                    if(j==i)
                        continue;
                    newArray[posAdd]=listPlayers[j];
                    posAdd++;
                }
                listPlayers=newArray;
            }
        }
        System.out.println("Il player" + listPlayers[0].getPlayerName() + "Ha vinto");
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
        listPlayers = new Player[MIN_PLAYER];

        for (int i = 0; i < listPlayers.length; i++) {
            String name = "";
            char symbol;
            System.out.println("Player " + (i + 1));
            name = input.getString("Insert name: ");
            do {
                symbol = input.getString("Insert symbol: ").charAt(0);
                isValidPlayer = isUniqSymbol(symbol);
            } while (isValidPlayer);
            listPlayers[i] = new Player(name, symbol);
            bank.transfer(listPlayers[i], START_AMOUNT);
            board.getListCells()[listPlayers[i].getPlayerPosition()].addPlayer(listPlayers[i]);
            System.out.println();
        }

        for (Player listPlayer : listPlayers) {
            System.out.println(listPlayer.toString());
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
                    lost = turn(player);
                    System.out.println();
                    //showBoard();
                    break;

                default:
                    System.out.println("Not valid, Retry");
            }
        } while(option != 2);

        return lost;
    }

    private int movePlayer(Player player, int numberDice) {
        board.getListCells()[player.getPlayerPosition()].removePlayer(player);
        int totalPositionPlayer = player.getPlayerPosition() + numberDice;
        if (totalPositionPlayer > board.getListCells().length)
            bank.transfer(player, board.getListCells()[0].getCost());
        int currentPositionPlayer = (player.getPlayerPosition() + numberDice) % board.getListCells().length;
        player.setPlayerPosition(currentPositionPlayer);
        board.getListCells()[currentPositionPlayer].addPlayer(player);
        return board.getListCells()[currentPositionPlayer].getCost();
    }

    private boolean turn(Player player) {
        int numberDice = 0;
        for (int i = 0; i < listDice.length; i++) {
            numberDice += listDice[i].rollDice();
        }
        System.out.println(player.getPlayerName() + " is rolling the dice and the number is " + numberDice);
        int valueOfCell = movePlayer(player, numberDice);
        player.setBalance(valueOfCell);
        System.out.println(player.showBalance());
        return player.isValidBalance();
    }

    private boolean isUniqSymbol(char symbol) {
        for (Player listPlayer : listPlayers) {
            if (listPlayer == null)
                return false;
            if (listPlayer.getPlayerSymbol() == symbol) {
                System.out.println("There are two player with the same symbol");
                System.out.println();
                return true;
            }
        }
        return false;
    }
}
