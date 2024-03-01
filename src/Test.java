public class Test {

    public static void main(String[] args) throws CloneNotSupportedException {

        Game game = new Game();

        int numberPlayer = game.numberOfPlayer();
        Player[] listPlayers = new Player[numberPlayer];
        for (int i = 0; i < numberPlayer; i++) {
            System.out.println("Player " + i + ": ");
            listPlayers[i] = game.addSinglePlayer();
        }

        game.addPlayerInGame(listPlayers, numberPlayer);

        System.out.println();
        game.printListOfPlayerInGame();

        System.out.println();
        System.out.println();

        game.showMenu();



    }

}
