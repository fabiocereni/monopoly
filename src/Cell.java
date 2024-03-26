import java.util.Arrays;
import java.util.Random;

public class Cell {

    private static final int START_COST = 100;
    private static final int MIN_COST = 50;
    private static final int MAX_COST = 150;
    private static final int WIDTH = 24;
    private static final int HEIGHT = 7;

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
        //else if (cellType == CellType.TOLL )
            return new Random().nextInt(MIN_COST, MAX_COST + 1) * (-1);
        //return 0;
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

    public char[][] cellMatrix(){
        char[][] matrix = new char[HEIGHT][WIDTH];

        for(int i = 0; i < HEIGHT; i++){
            for(int j = 0; j < WIDTH; j++){
                if(i == 0 || i == HEIGHT - 1)
                    matrix[i][j] = '-';
                else if(j == 0 || j == WIDTH - 1)
                    matrix[i][j] = '|';
                else if(i == 1 && j <= cellType.toString().length())
                    matrix[i][j] = cellType.toString().charAt(j - 1);
                else
                    matrix[i][j] = ' ';
            }
        }

        String tmp = "";
        if (this.cellType != CellType.PARKING) {
            tmp = (cost < 0 ? -cost : cost) + " CHF";
            if (this.cellType == CellType.START)
                tmp = "Ricevi " + tmp;
            else //if (this.cellType == CellType.TOLL)
                tmp = "Paga " + tmp;
        }

        int space = 0;
        for(int j = 0; j < WIDTH - 1; j++){
            if(j < tmp.length())
                matrix[2][j + 1] = tmp.charAt(j);
            if(j < listPlayers.length){
                matrix[5][j + space++ + 1 ] = listPlayers[j].getPlayerSymbol();
            }
        }

        return matrix;
    }

    public CellType getCellType() {
        return cellType;
    }

    @Override
    public String toString() {
        char[][] matrix = cellMatrix();

        String string  = "";
        for(int i = 0; i < HEIGHT; i++){
            for(int j = 0; j < WIDTH; j++){
                string += matrix[i][j];
            }
            string += "\n";
        }
        return string;
    }
}
