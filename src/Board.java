import java.util.Arrays;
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
        //tolgo 4 da array(nomi) go,parking,2 tax = 6
        Random ramdom=new Random();

        Name[] nomi = Name.values();
        listCells[0] = new Go();
        listCells[listCells.length/2]=new Parking();
        int cntStazione = 0;
        for(int i = (width - 1) / 2; i < listCells.length - 1 || cntStazione==4; i = i + (width - 1))
            listCells[i] = new Station(nomi[4+cntStazione]);
        //aggiungo a caso le due tasse
        int cntAdd;
        do{
            cntAdd=ramdom.nextInt(listCells.length);
        }while(listCells[cntAdd]!=null);
        listCells[cntAdd]=new LuxuryTax();
        do{
            cntAdd=ramdom.nextInt(listCells.length);
        }while(listCells[cntAdd]!=null);
        listCells[ramdom.nextInt(listCells.length)]=new PercentageTax();

        Name[] tmp = new Name[nomi.length - 8];
        for (int i = 0; i < tmp.length; i++) {
            tmp[i] = nomi[i + 8];
        }


        nomi = Arrays.copyOf(tmp, tmp.length);

        int first = numberCells %2 == 0 ? numberCells/2 : (numberCells - 1)/2;
        listCells[first] = new Parking();
        int cntName=0;
        //qui nell'array ci devpono essere solo le cose casuali
        nomi=shuffleArray(nomi);
        for (int j = 0; j < listCells.length; j++) {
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
        for (int i = 0; i < listCells.length; i++){
            for (int j = listCells.length / 2; j < listCells.length / 2 + 9; j++) {
                tabella += listCells[j].toString().substring(0, listCells[i].toString().length() - 1);
            }
            break;
        }
        return tabella;
    }

}
