import java.util.Arrays;
import java.util.Random;

public class Table {

    Cell[] cells;
    static private final int MIN_COST = 50,MAX_COST = 150;

    public Table(int numberOfCell) {
        cells = new Cell[numberOfCell];
        createTable();
    }

    //Crea l'ordine LOGICO della tabella
    private void createTable() {
        cells[0] = new Cell(CellType.START, 100);
        for (int i = 1; i < cells.length; i++) {
            //[serve per distrubuire le tipologie][costo casella]
            cells[i] = new Cell(CellType.values()[randomIntValue(1, CellType.values().length - 1)], -1 * randomIntValue(MIN_COST,MAX_COST));
        }
    }
    //bound è compreso
    private int randomIntValue(int origin,int bound){
        return new Random().nextInt(origin,(bound+1));
    }

    public void tableGenerator(int width, int height, Player[] listPlayers){

        for(int i = 0; i < cells.length; i++){
            for(int j = 0; j < listPlayers.length; j++) {
                if (listPlayers[j].getPositionPlayer() == i)
                    cells[i].addWords(cells[i].splitWords(listPlayers[j].getSymbol() + ""), 5);
            }
        }

        for(int i = 0; i < cells.length; i++){
            for(int j = 0; j < 7; j++) {
                for(int k = 0; k < 24; k++) {
                    System.out.print(cells[i].cellGenerator()[j][k]);
                }
                System.out.println();
            }
            System.out.println();
        }
//        height = height - 2;
//
//        //Stampa la prima riga del tabellone
//        for(int row = 0; row < 7; row++){
//            for(int cell = 0; cell < width; cell++) {
//                for (int column = 0; column < 24; column++) {
//                    System.out.print(cells[cell].cellGenerator(listPlayers)[row][column]);
//                }
//            }
//            System.out.println();
//        }
//
//        //Stampa le righe con solo due caselle nel tabellone
//        int last = width;
//        int current = last;
//        for(int i = 0; i < height; i++){
//            last = current + i * 2;
//            for(int row = 0; row < 7; row++){
//                for(int cell = last; cell < last + 2; cell++) {
//                    for (int column = 0; column < 24; column++) {
//                        System.out.print(cells[cell].cellGenerator(listPlayers)[row][column]);
//                    }
//                    System.out.print(" ".repeat(24 * (width-2)));
//                }
//                System.out.println();
//            }
//        }
//
//        //Stampa l'ultima riga nel tabellone
//        last = width + height * 2;
//        for(int row = 0; row < 7; row++){
//            for(int cell = last; cell < last + width; cell++) {
//                for (int column = 0; column < 24; column++) {
//                    if(cell != last + width - 1)
//                        System.out.print(cells[cell].cellGenerator(listPlayers)[row][column]);
//                    else
//                        System.out.print(cells[cells.length - 1].cellGenerator(listPlayers)[row][column]);
//                }
//            }
//            System.out.println();
//        }
    }

}
