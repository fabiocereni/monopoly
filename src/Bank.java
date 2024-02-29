public class Bank {
    private double balance = 1000000;

    public int setStartBalancePlayer() {
        balance -= 2000;
        return 2000;
    }

    //fa la transazione (la banca puo rimandere senza soldi?)
    public boolean transfer(Player player, double amount){
        if(player == null)//questo controllo server?? sappiamo già c
            return false;

        this.balance += -1 * amount;
        player.setBalance(amount);
        showTransfer(player,amount);
        return true;
    }
    //visualizza la transazione appena fatta
    public void showTransfer(Player player,double amount){
        if(amount > 0)
            System.out.println(">Transfer completed!\t+" + amount + " CHF to " + player.getName());
        else if( amount < 0)
            System.out.println(">Transfer completed!\t" + amount + " CHF from " + player.getName());
    }

    public double getBalance() {
        return balance;
    }
}
