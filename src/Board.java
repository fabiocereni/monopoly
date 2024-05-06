import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Board {

    private static final int WIDTH_CELL = 24;
    private static final int HEIGHT_CELL = 7;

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
        //tolgo 4 da array(nomi) go,parking,2 tax,2 jail = 10
        Random ramdom=new Random();

        Name[] nomi = Name.values();

        listCells[0] = new Go();

        listCells[width + height - 2] = new Parking();

        // inizializzo le stazioni
        String[] stazione={"stazione sud","stazione ovest","stazione nord","stazione est"};
        int cntStazione = 0;
        for(int i = (width - 1) / 2; i < listCells.length - 1 || cntStazione!=4; i = i + (width - 1)){
            listCells[i] = new Station(stazione[cntStazione]);
            cntStazione++;
        }
        //aggiungere vai in prigione e prigione
        listCells[listCells.length / 4] = new GoToJail();
        listCells[(listCells.length / 4) * 3] = new Jail();

        Cell[] tmp = new Cell[listCells.length - 8];
        tmp[0] = new LuxuryTax();
        tmp[1] = new PercentageTax();

        //aggiungere 6 caselle a casa di transito
        for(int i = 2; i < 8; i++)
           tmp[i] = new TransitoTmp();

        // aggiungo le proprietà
        for (int i = 8; i < tmp.length; i++) {
            tmp[i] = new Property(Name.values()[i - 8].toString());
        }

        // mischio
        tmp = shuffleArray(tmp);

        // inserisco nella lista di celle
        int countForProperty = 0;
        for (int i = 0; i < listCells.length; i++) {
            if (listCells[i] == null)
                listCells[i] = tmp[countForProperty++];
        }
    }

    static Cell[] shuffleArray(Cell[] array) {
        Random rand = new Random();
        for (int i = 0; i < array.length; i++) {
            int randomIndexToSwap = rand.nextInt(array.length);
            Cell temp = array[randomIndexToSwap];
            array[randomIndexToSwap] = array[i];
            array[i] = temp;
        }
        return array;
    }

    public Cell[] getListCells() {
        return listCells;
    }

    @Override
    public String toString() {

        // prima riga della tabella
        String str = "-".repeat((WIDTH_CELL - 1) * width + 1) + "\n";

        int count = width + (height - 2);
        str += "|";
        for (int i = 0; i < width; i++) {
            str += listCells[count].getName();
            str += " ".repeat(WIDTH_CELL - 2 - listCells[count].getName().length());
            str += "|";
            count++;
        }
        str += "\n";

        for (int i = 0; i < 3; i++) {
            str += "|";
            for (int j = 0; j < width; j++) {
                str += " ".repeat(WIDTH_CELL-2);
                str += "|";
            }
            str += "\n";
        }
        str += "-".repeat((WIDTH_CELL - 1) * width + 1) + "\n";


        // colonne
        int countSx = width + height - 2 - 1;
        int countDx = width + height + 8 + 1;
        // ripeto per 9 celle
        for (int i = 0; i < width - 2; i++) {
            // cella di sx
            str += "|";
            str += listCells[countSx].getName();
            str += " ".repeat(WIDTH_CELL - 2 - listCells[countSx].getName().length());
            str += "|";
            countSx--;
            // crea lo spazio da una colonna all'altra
            str += " ".repeat((WIDTH_CELL - 1) * (width - 2) - 1);
            // cella di dx
            str += "|";
            str += listCells[countDx].getName();
            str += " ".repeat(WIDTH_CELL - 2 - listCells[countDx].getName().length());
            str += "|";
            countDx++;
            str += "\n";

            for (int j = 0; j < 3; j++) {
                str += "|";
                str += " ".repeat(WIDTH_CELL-2);
                str += "|";
                str += " ".repeat((WIDTH_CELL - 1) * (width - 2) - 1);
                str += "|";
                str += " ".repeat(WIDTH_CELL-2);
                str += "|";
                str += "\n";
            }
            if (i != 8) {
                str += "-".repeat(WIDTH_CELL);
                str += " ".repeat((WIDTH_CELL - 1) * (width - 2) - 1);
                str += "-".repeat(WIDTH_CELL) + "\n";
            }
        }

        // ultima riga della tabella
        str += "-".repeat((WIDTH_CELL - 1) * width + 1) + "\n";

        count = width - 1;
        str += "|";
        for (int i = 0; i < width; i++) {
            str += listCells[count].getName();
            str += " ".repeat(WIDTH_CELL - 2 - listCells[count].getName().length());
            str += "|";
            count--;
        }
        str += "\n";

        for (int i = 0; i < 3; i++) {
            str += "|";
            for (int j = 0; j < width; j++) {
                str += " ".repeat(WIDTH_CELL-2);
                str += "|";
            }
            str += "\n";
        }
        str += "-".repeat((WIDTH_CELL - 1) * width + 1) + "\n";

        return str;
    }

}
