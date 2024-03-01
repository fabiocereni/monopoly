public class Bank {
    private double balance = 1000000;

    public double getBalance() {
        return balance;
    }

    public boolean transfer(Player player, double amount){
        if(player == null)
            return false;

        this.balance += -1 * amount;
        if(!player.setBalance(amount)) {
            System.out.println("HA PERSO");
            return false;
        }
        showTransfer(player, amount);
        return true;
    }
    private void showTransfer(Player player,double amount) {
        System.out.println(">Transfer completed!\t" + amount + " CHF from " + player.getName() + "\nThe balance of bank is " + balance);
    }
}
