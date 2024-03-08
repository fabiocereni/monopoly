import java.util.Arrays;
import java.util.Random;

public class Cell {

    private static final int START_COST = 100;
    private static final int MIN_COST = 50;
    private static final int MAX_COST = 150;
    private CellType cellType;
    private final int cost;
    private Player[] listPlayers = new Player[0];
    private int numberPlayer = 0;

    public Cell(CellType cellType) {
        this.cellType = cellType == null ? CellType.TOLL : cellType;
        this.cost = signValueCell();
    }

    private int signValueCell() {
        if (cellType.toString().equals("START"))
            return START_COST;
        return new Random().nextInt(MIN_COST, MAX_COST + 1) * (-1);
    }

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

    @Override
    public String toString() {
        String string = cellType + " " + cost;
        for (int i = 0; i < listPlayers.length; i++) {
            string = string + " " + listPlayers[i].getPlayerSymbol();
        }
        return string;
    }
}
