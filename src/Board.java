import java.util.List;
import java.util.Random;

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
        int cntName=0;
        Name[] nomi=shuffleArray(Name.values());
        for (int j = 0; j < listCells.length-1; j++) {
                if (listCells[j] == null)
                    listCells[j] = new Property(nomi[cntName++]);

        }
    }



    static Name[] shuffleArray(Name[] array)
    {
        Random rand = new Random();

        for (int i = 0; i < array.length; i++) {
            int randomIndexToSwap = rand.nextInt(array.length);
            Name temp = array[randomIndexToSwap];
            array[randomIndexToSwap] = array[i];
            array[i] = temp;
        }
        return array;
    }

    public Cell[] getListCells() {
        return listCells;
    }

    @Override
    public String toString(){
        String tabella = "";
        for (Cell x : listCells){
            tabella += x+ "\n";
        }
        return tabella;
    }

}
