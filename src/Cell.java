import java.util.Arrays;
import java.util.Random;

public abstract class Cell {

    private static final int WIDTH = 24;
    private static final int HEIGHT = 7;
    private Name name;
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

    @Override
    public String toString() {
        StringBuilder cella = new StringBuilder("");

        for (int i = 0; i < HEIGHT; i++) {
            switch (i) {
                case 0: case HEIGHT - 1:
                    if (i == HEIGHT - 1) {
                        for (int j = 0; j < WIDTH; j++) cella.append("-");
                    } else {
                        for (int j = 0; j < WIDTH; j++) cella.append("-");
                        cella.append("\n");
                    }

                    break;
                case 1:
                    cella.append("|");
                    for (int j = 0; j < WIDTH - 2; j++) {
                        if (j < this.getNome().length())
                            cella.append(this.getNome().charAt(j));
                        else
                            cella.append(" ");
                    }
                    cella.append(Color.NERO);
                    cella.append("|\n");
                    break;
                case 2:
                    cella.append("|");
                    String stringPaga = "Paga " + this.cost;
                    for (int j = 0; j < WIDTH - 2; j++) {
                        if (!this.getNome().equals("Parking")) {
                            if (j < stringPaga.length())
                                cella.append(stringPaga.charAt(j));
                            else
                                cella.append(" ");
                        } else {
                            cella.append(" ");
                        }
                    }
                    cella.append("|\n");
                    break;

                case 5:
                    cella.append("|");
                    String symbolOfPlayer = "";
                    for (int k = 0; k < listPlayers.length; k++) {
                        symbolOfPlayer += listPlayers[k].getPlayerSymbol() + " ";
                    }
                    for (int j = 0; j < WIDTH - 2; j++) {
                        if (j < symbolOfPlayer.length()) {
                            cella.append(symbolOfPlayer.charAt(j));
                        } else {
                            cella.append(" ");
                        }
                    }
                    cella.append("|\n");
                    break;

                default:
                    cella.append("|");
                    cella.append(" ".repeat(WIDTH - 2));
                    cella.append("|\n");

            }
        }

        return cella.toString();
    }

    public abstract String getNome();

}
