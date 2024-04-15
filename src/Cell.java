import java.util.Arrays;
import java.util.Random;

public abstract class Cell {
    private static final int WIDTH = 24;
    private static final int HEIGHT = 7;

    private final int cost;
    private Player[] listPlayers = new Player[0];
    private int numberPlayer = 0;

    public Cell() {
        this.cost = signValueCell();
    }

    protected abstract int signValueCell();

    public void addPlayer(Player player) {
        if (player == null)
            return;
        if (numberPlayer == listPlayers.length) {
            Player[] tmp = Arrays.copyOf(listPlayers, listPlayers.length + 1);
            listPlayers = Arrays.copyOf(tmp, tmp.length);
        }
        listPlayers[numberPlayer++] = player;
    }

    public void removePlayer(Player player) {
        if (player == null)
            return;

        Player[] tmp = new Player[listPlayers.length - 1];
        int numberPlayerTmp = 0;

        for (int i = 0; i < listPlayers.length; i++) {
            if (!player.getPlayerName().equals(listPlayers[i].getPlayerName())) {
                tmp[numberPlayerTmp++] = listPlayers[i];
            }
        }
        listPlayers = Arrays.copyOf(tmp, tmp.length);
        numberPlayer = numberPlayerTmp;
    }

    public Player[] getListPlayers() {
        return listPlayers;
    }

    public int getCost() {
        return cost;
    }

    public String toString(Name name) {
        String string  = "";

        for (int i = 0; i < WIDTH; i++) {
            string += "-";
        }

        for (int i = 0; i < HEIGHT; i++) {
            for (int j = 0; j < WIDTH; j++) {
                if (j == 0 || j == WIDTH - 1)
                    string += "|";
                else if (i < name.toString().length())
                    string += name.toString().charAt(j - 1);
                else
                    string += " ";
            }
        }

        for (int i = 0; i < WIDTH; i++) {
            string += "-";
        }

        return string + this.getClass();
    }
}
