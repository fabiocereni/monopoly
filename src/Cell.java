public class Cell {

    private int id = 0;//serve veramnete??
    private CellType name;
    private final int cost;
    public Cell(CellType name, int cost) {
        id++;
        this.name = name == null ? CellType.TOLL: name;
        this.cost = cost <= 0 ? 100 : cost;
    }

}
