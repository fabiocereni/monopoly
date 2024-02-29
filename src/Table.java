import java.util.Random;

public class Table {

    Cell[] cells;
    static private final int MIN_COST = 50;
    static private final int MAX_COST = 150;

    public Table(int numberOfCell) {
        cells = new Cell[numberOfCell];
        createCells();
    }

    private void createCells() {
        cells[0] = new Cell(CellType.START, 100);
        for (int i = 1; i < cells.length; i++) {
            //[serve per distrubuire le tipologie][costo casella]
            cells[i] = new Cell(CellType.values()[randomIntValue(1, CellType.values().length)-2], randomIntValue(MIN_COST,MAX_COST));
        }
    }
    //bound è compreso
    private int randomIntValue(int origin,int bound){
        return (new Random()).nextInt(origin,(bound+1));
    }
    //serve per generare il tipo della cella
    //per ora inutile
    private CellType generateTypeCell() {
        int numberOfType = CellType.values().length;
        return CellType.values()[(int) (Math.random() * numberOfType + 1)];
    }
    //visualizza la tabella
    public void show(){

    }

}
