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

        System.out.println("{La banca ha INVIATO "  + ammount + " A " + player.getName() + " }");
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

        System.out.println("{La banca ha RICEVUTO "  + ammount + " DA " + player.getName() + " }");
        return true;
    }

    public boolean transfer(Player sender, double ammount, Player receiver) {
        if (sender == null || receiver == null || ammount < 0){
            System.out.println("---ERRORE IN BANCA QUALCOSA E' ANDATO STORTO NEL TRASFERIMENTO TRA GIOCATORI---");
            return false;
        }

        if(sender.getBalance() < ammount){
            receiver.setBalance(receiver.getBalance() + sender.getBalance());
            sender.setBalance(0);
            return true;
        }

        sender.setBalance(sender.getBalance() - ammount);
        receiver.setBalance(receiver.getBalance() + ammount);

        System.out.println("{ " + sender.getName() + " ha INVIATO " + ammount + " A " + receiver.getName() + " }");
        return true;
    }


    //DA ELIMINAREEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEe
    public double getBankAssets() {
        return bankAssets;
    }
}
