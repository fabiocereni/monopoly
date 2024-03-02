public class Test {

    public static void main(String[] args) throws CloneNotSupportedException {

        Game game = new Game();

        int numberPlayer = game.numberOfPlayer();
        game.addPlayer(numberPlayer);

        System.out.println();
        game.printListOfPlayerInGame();

        System.out.println();
        System.out.println();

        game.showMenu(0);



    }

}
