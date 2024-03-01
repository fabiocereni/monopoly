public class Test {

    public static void main(String[] args) throws CloneNotSupportedException {

        Game game = new Game();

        game.generateBank();

        int numberPlayer = game.numberOfPlayer();
        Player[] listPlayers = new Player[numberPlayer];
        for (int i = 0; i < numberPlayer; i++) {
            System.out.println("Player " + i + ": ");
            listPlayers[i] = game.addSinglePlayer();
        }

        game.addPlayerInGame(listPlayers);

        game.printListOfPlayerInGame();

        System.out.println(game.bank.getBalance());


    }

}
