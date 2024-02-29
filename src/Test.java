public class Test {

    public static void main(String[] args) {

        Bank bank = new Bank();

        Player p1 = new Player("Fabio" , "F", 2000);
        Player p2 = new Player("Kevin", "K",2000);

        Player[] players = {p1, p2};

        for (Player player : players) {
            player.getToString();
        }

        System.out.println("The balance of bank is " + bank.getBalance());

        bank.transfer(p1,-1000);
        bank.transfer(p1,2000);

    }

}
