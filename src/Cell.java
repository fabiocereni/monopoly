import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Random;

public abstract class Cell {

    protected static final int MIN_TOOL = 50;
    protected static final int MAX_TOOL = 150;
    private String nameCell;
    private String description=".";
    private ArrayList<Player> listPlayerInCell = new ArrayList<>();
    private int cntPlayer=0;

    private PropertyName type;

    public Cell(String nameCell) {
        this.nameCell = nameCell;
        type = null;
    }

    public Cell(PropertyName type) {
        this.nameCell = type.name();
        this.type = type;
    }

    public abstract String getDescription();

    // aggiungo il player alla cella
    public void addPlayer(Player player) {
        if (player == null)
            return;
        listPlayerInCell.add(player);
    }

    // rimuove giocatore dalla cella
    public void removePlayer(Player player) {
        if (player == null)
            return;
        listPlayerInCell.remove(player);
    }

    public String getNameCell() {
        return nameCell;
    }

    public ArrayList<Player> getListPlayerInCell() {
        return listPlayerInCell;
    }

    public PropertyName getType() {
        return type;
    }
}
