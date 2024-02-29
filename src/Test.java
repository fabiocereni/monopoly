public class Test {

    public static void main(String[] args) {

        Bank bank = new Bank();

        Player p1 = new Player("Fabio" , "F", bank.setStartBalancePlayer(), 1);
        Player p2 = new Player("Kevin", "K", bank.setStartBalancePlayer(), 2);

        Player[] players = {p1, p2};

        for (int i = 0; i < players.length; i++) {
            players[i].getToString();
        }

        System.out.println("The balance of bank is " + bank.getBalance());


    }

}
