import java.util.Random;

public class Table {

    Cell[] cells;

    public Table(int numberOfCell) {
        cells = new Cell[numberOfCell];
        createCells();
    }

    private void createCells() {
        Random random = new Random();
        cells[0] = new Cell(CellType.START, 100);
        for (int i = 1; i < cells.length; i++) {
            cells[i] = new Cell(CellType.values()[random.nextInt(1, CellType.values().length)], random.nextInt(50, 151));
        }
    }

    private CellType generateTypeCell() {
        int numberOfType = CellType.values().length;
        return CellType.values()[(int) (Math.random() * numberOfType + 1)];
    }

}
