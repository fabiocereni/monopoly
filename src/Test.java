import java.sql.SQLOutput;

public class Test {

    public static void main(String[] args) throws CloneNotSupportedException {

        Game game = new Game();

        int numberPlayer = game.numberOfPlayer();
        game.addPlayer(numberPlayer);

        System.out.println();
        game.printListOfPlayerInGame();

        System.out.println();
        System.out.println();

        game.showTable(game.getListPlayers());
        System.out.println();

        boolean repeat = true;

        do {

            game.generateDice();
            Player[] listPlayer = game.getListPlayers();

            for (int i = 0; i < listPlayer.length; i++) {
                int choose = 0;
                do {
                    System.out.println(listPlayer[i].getName().toUpperCase() + "'S TURN");
                    choose = game.showMenu(0);
                    switch (choose) {
                        case 1:
                            System.out.println("Balance of player " + listPlayer[i].getName() + " is " + listPlayer[i].getBalance());
                            System.out.println();
                            break;

                        case 2:
                            int numberDice = game.rollDice();
                            System.out.println("Player " + listPlayer[i].getName() + " is rolling the dice and the number is " + numberDice);
                            listPlayer[i].setPositionPlayer(numberDice);
                            game.showTable(listPlayer);
                            break;

                        default:
                            System.out.println("Value not valid");
                            break;
                    }


                } while (choose != 2);

                for (Player player : listPlayer) {
                    if (player.getBalance() <= 0) {
                        repeat = false;
                        break;
                    }
                }
                if (!repeat)
                    break;
            }
        } while (repeat);

        System.out.println("Ciao");

    }

}
