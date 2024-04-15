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
        for(int i=(width - 1) / 2;i<listCells.length-1;i=i+(width - 1))
            listCells[i]=new Station();



        /*
        int last = (width - 1) / 2;
        int span = 2 * last;
        listCells[last] = new Cell(CellType.STAZIONE_SUD);
        last += span;
        listCells[last] = new Cell(CellType.STAZIONE_OVEST);
        last += span;
        listCells[last] = new Cell(CellType.STAZIONE_NORD);
        last += span;
        listCells[last] = new Cell(CellType.STAZIONE_EST);
    */
        int first = numberCells %2 == 0 ? numberCells/2 : (numberCells - 1)/2;
        listCells[first] = new Parking();
        for (int i = 1; i < listCells.length; i++)
            if (listCells[i] == null)
                listCells[i] = new Property(Name.VIA_TEST);
    }

    public Cell[] getListCells() {
        return listCells;
    }

    @Override
    public String toString(){
        for (Cell x : listCells){
            System.out.println(x);
            System.out.println(Color.NERO);
        }

        return "";
    }
        /*String board = "";

        //STAMPA LA PRIMA RIGA
        int first = numberCells %2 == 0 ? numberCells/2 : (numberCells - 1)/2;
        for (int i = 0; i < 7; i++) {
            for (int c = first; c < first + width; c++) {
                for (int j = 0; j < 24; j++) {
                    board += listCells[c].cellMatrix()[i][j];
                }
            }
            board += "\n";
        }

        //STAMPA LE COPPIE
        int cont = 0;
        first = first - 1;
        int last = first + width;
        while (cont < height - 2){

            for(int i = 0; i < 7; i++){
                for(int j = 0; j < 24; j++){
                    board += listCells[first].cellMatrix()[i][j];
                }
                board += " ".repeat(24 * (width - 2));
                for(int j = 0; j < 24; j++){
                    board += listCells[last].cellMatrix()[i][j];
                }

                board += "\n";
            }

            last++;
            first--;
            cont++;
        }

        //STAMPA L'ULTIMA RIGA
        first = first - 1;
        for (int i = 0; i < 7; i++) {
            for (int c = first; c >= 0; c--) {
                for (int j = 0; j < 24; j++) {
                    board += listCells[c].cellMatrix()[i][j];
                }
            }
            board += "\n";
        }

        return board;
    }*/
}
