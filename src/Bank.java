public class Bank {
    private double bankAssets;

    public Bank(double bankStartingAssets) {
        this.bankAssets = bankStartingAssets;
    }

    public boolean send(Player player, double ammount){
        if(player == null || ammount < 0 || bankAssets < ammount){
            System.out.println("---ERRORE IN BANCA--QUALCOSA E' ANDATO STORTO---");
            return false;
        }

        this.bankAssets -= ammount;
        player.setBalance(player.getBalance() + ammount);

        return true;
    }

    public boolean receive(Player player, double ammount){
        if(player == null || ammount < 0){
            System.out.println("---ERRORE IN BANCA--QUALCOSA E' ANDATO STORTO---");
            return false;
        }

        if(player.getBalance() < ammount){
            this.bankAssets += player.getBalance();
            player.setBalance(0);
            return true;
        }

        player.setBalance(player.getBalance() - ammount);
        this.bankAssets += ammount;

        return true;
    }

    //DA ELIMINAREEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEe
    public double getBankAssets() {
        return bankAssets;
    }
}
