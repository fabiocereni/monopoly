import java.util.List;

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

        listCells[0] = new Go();

        //STAZIONI
        for(int i = (width - 1) / 2; i < listCells.length - 1 ; i = i + (width - 1))
            listCells[i] = new Station();

        int first = numberCells %2 == 0 ? numberCells/2 : (numberCells - 1)/2;
        listCells[first] = new Parking();
        for (int j = 0; j < Name.values().length; j++) {
            for (int i = 1; i < listCells.length; i++)
                if (listCells[i] == null)
                    listCells[i] = new Property(Name.values()[j]);
        }


    }

    public Cell[] getListCells() {
        return listCells;
    }

    @Override
    public String toString(){
        String tabella = "";
        for (Cell x : listCells){
            tabella += x.toString() + "\n";
        }
        return tabella;
    }

}
