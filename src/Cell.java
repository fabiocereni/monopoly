public class Cell {

    private static int id;
    private CellType name;
    private int cost;

    public Cell(CellType name, int cost) {
        id++;
        this.name = name;
        this.cost = cost;
    }

}
