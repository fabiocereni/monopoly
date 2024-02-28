public class Bank {
    private double balance = 1000000;

    public boolean transfer(Player player, double amount){
        if(player == null)
            return false;

        this.balance += -1 * amount;
        player.setBalance(amount);

        if(amount > 0)
            System.out.println(">Transfer completed!\t+" + amount + " CHF to " + player.getName());
        else if( amount < 0)
            System.out.println(">Transfer completed!\t" + amount + " CHF from " + player.getName());

        return true;
    }
}
