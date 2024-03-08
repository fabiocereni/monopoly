public class Board {

    private int width;
    private int height;
    private int numberCells;
    private Cell[] listCells;

    public Board(int width, int height) {
        this.width = width < 3 ? 5 : width;
        this.height = height < 3 ? 5 : height;
        numberCells = width * 2 + (height - 2) * 2;
        listCells = new Cell[numberCells];
        initialCell();
    }

    private void initialCell() {
        listCells[0] = new Cell(CellType.START);
        for (int i = 1; i < listCells.length; i++)
            listCells[i] = new Cell(CellType.TOLL);
    }

    public Cell[] getListCells() {
        return listCells;
    }
}
