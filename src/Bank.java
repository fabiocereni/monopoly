public class Bank {

    private double balance = 1000000;

    public void transfer(Player player, double amount) {
        if (player == null)
            return;

        balance += -1 * amount;
        player.setBalance(amount);
    }

    @Override
    public String toString() {
        return "Bank{" +
                "balance=" + balance +
                '}';
    }
}
