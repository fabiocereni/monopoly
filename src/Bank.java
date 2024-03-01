public class Bank {
    private double balance = 1000000;

    public double getBalance() {
        return balance;
    }

    public int setStartBalance() {
        balance -= 2000;
        return 2000;
    }

    //fa la transazione (la banca puo rimandere senza soldi?)
    //se ammunt positivo da soldi al player se negativo toglie soldi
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
    //visualizza la transazione appena fatta
    public void showTransfer(Player player,double amount) {
        System.out.println(">Transfer completed!\t" + amount + " CHF from " + player.getName() + "\nThe balance of bank is " + balance);
    }
}
