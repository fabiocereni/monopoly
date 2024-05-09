public class Bank {

    private static double balance = 1000000;

    public static boolean trasfer(Player playerPagante,Player playerRicevente,double amount){
        if(playerPagante==null || playerRicevente==null)
            return false;
        //il pagante non ha abbastanza soldi trasferisce quello che ha
        if(playerPagante.getBalance()<amount){
            double tmpAmount=playerPagante.getBalance()-amount;
            playerRicevente.setBalance(playerRicevente.getBalance()+tmpAmount);
            return false;
        }

        //toglie soldi al pagante da soldi al ricevente
        playerPagante.setBalance(playerPagante.getBalance()+amount);
        playerRicevente.setBalance(playerRicevente.getBalance()+amount);
        return true;
    }

    //paga o prende da banca
    //positivo paga la banca,negativo da alla banca
    public static boolean transfer(Player player, double amount) {
        if (player == null)
            return false;
        if(player.isValidBalance()){
            System.out.println("Player lost!");
            return false;
        }

        balance += -1 * amount;
        player.setBalance(player.getBalance()+amount);
        return true;
    }

    @Override
    public String toString() {
        return "Bank{" +
                "balance=" + balance +
                '}';
    }

}
