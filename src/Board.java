import java.util.*;

public class Board {

    private static final int START_COUNT_CELL_BELOW = 10;
    private static final int START_COUNT_CELL_UP = 20;
    private static final int START_COUNT_CELL_SX = START_COUNT_CELL_UP - 1;
    private static final int START_COUNT_CELL_DX = START_COUNT_CELL_UP + 11;
    private static final int JAIL_POSITION = 10;

    private static final int WIDTH_CELL = 23;
    private static final int HEIGHT_CELL = 7;

    private static final int WIDTH = 11;
    private static final int HEIGHT = WIDTH - 2;

    private ArrayList<Cell> listCell = new ArrayList<>();

    public Board() {
        inizializzaCelle();
    }

    // inizializzo le celle
    private void inizializzaCelle() {
        int totalNumberCell = WIDTH * 2 + HEIGHT * 2;
        // creo dimensione arraylist
        for (int i = 0; i < totalNumberCell; i++) {
            listCell.add(null);
        }
        // posiziono le celle
        listCell.set(0, new Go());
        listCell.set(JAIL_POSITION, new Jail());
        listCell.set(30, new GoToJail());
        listCell.set(20, new Parking());

        // posiziono le stazioni
        ArrayList<Cell> tmpListStation = new ArrayList<>();
        tmpListStation.add(new Station("STAZIONE SUD"));
        tmpListStation.add(new Station("STAZIONE OVEST"));
        tmpListStation.add(new Station("STAZIONE NORD"));
        tmpListStation.add(new Station("STAZIONE EST"));
        int startPosizionStation = 5;
        for (int i = 0; i < tmpListStation.size(); i++) {
            listCell.set(startPosizionStation, tmpListStation.get(i));
            startPosizionStation += 10;
        }

        // posiziono le tasse e proprieta
        ArrayList<Cell> tmpList = new ArrayList<>();
        tmpList.add(new LuxuryTax());
        tmpList.add(new PercentageTax());
        for (int i = 0; i < PropertyName.values().length; i++) {
            tmpList.add(new Property(PropertyName.values()[i]));
        }
        for (int i = 0; i < 6; i++) {
            tmpList.add(new Useless());
        }
        // shuffle array cosi' li disordino
        Collections.shuffle(tmpList);


        // unisco le proprieta con le altre
        int count = 0;
        for (int i = 0; i < listCell.size(); i++) {
            if (listCell.get(i) == null)
                listCell.set(i, tmpList.get(count++));
        }
    }

    public ArrayList<Cell> getListCell() {
        return listCell;
    }

    @Override
    public String toString() {
        StringBuilder board = new StringBuilder();

        // prima riga le celle partono da 20 fino a 30
        board.append(createLineOnTopBoard(START_COUNT_CELL_UP));


        // colonne laterali
        board.append(createLineOnLateralBoard(START_COUNT_CELL_DX, START_COUNT_CELL_SX));

        // ultima riga le celle partono da 10 fino a 0
        board.append(createLineOnBelowBoard(START_COUNT_CELL_BELOW));

        return board.toString();
    }

    // crea la linea sopra
    private String createLineOnTopBoard(int countForCell) {
        StringBuilder board = new StringBuilder();
        board.append("-".repeat(WIDTH_CELL * WIDTH)).append("\n");
        for (int i = 0; i < HEIGHT_CELL - 2; i++) {
            // SE RIGA DEL NOME
            if (i == 0) {
                for (int j = 0; j < WIDTH; j++) {
                    board.append("|");
                    if (listCell.get(countForCell) instanceof Property) {
                        board.append(((Property) listCell.get(countForCell)).getTipoCella().getColorCell().getColor()).append(listCell.get(countForCell).getNameCell()).append(ColorCell.NERO.getColor());
                    } else {
                        board.append(listCell.get(countForCell).getNameCell());
                    }
                    int lunghezzaNome = listCell.get(countForCell).getNameCell().length();
                    board.append(" ".repeat(WIDTH_CELL - 2 - lunghezzaNome));
                    countForCell++;
                    board.append("|");
                }
            }
            // riga per mostrare i costi
            else if (i == 1) {
                countForCell = START_COUNT_CELL_UP;
                for (int j = 0; j < WIDTH; j++) {
                    String description = "";
                    if (listCell.get(countForCell) instanceof IProperty) {
                        description = ((Property)listCell.get(countForCell)).getSiteCost();
                        description = ((Property) listCell.get(countForCell)).getTipoCella().getColorCell().getColor() + description + ColorCell.NERO.getColor();
                        board.append("|").append(description).append(" ".repeat(WIDTH_CELL - 2 - description.length() + 10)).append("|");
                    } else {
                        description = listCell.get(countForCell).getDescription();
                        board.append("|").append(description).append(" ".repeat(WIDTH_CELL - 2 - description.length())).append("|");
                    }
                    countForCell++;

                }
            }
            // PER I COSTI FARE UN ALTRO IF
            // PER I GIOCATORI UN ALTRO IF
            else if (i == 4) {
                countForCell = START_COUNT_CELL_UP;
                for (int j = 0; j < WIDTH; j++) {
                    if (!listCell.get(countForCell).getListPlayerInCell().isEmpty()) {
                        String nomi = "";
                        for (int k = 0; k < listCell.get(countForCell).getListPlayerInCell().size(); k++) {
                            nomi += listCell.get(countForCell).getListPlayerInCell().get(k).getPlayerSymbol() + " ";
                        }
                        board.append("|").append(nomi).append(" ".repeat(WIDTH_CELL - 2 - nomi.length())).append("|");
                    } else {
                        board.append("|").append(" ".repeat(WIDTH_CELL - 2)).append("|");
                    }
                    countForCell++;
                }
            } else if (i == 2) {
                countForCell = START_COUNT_CELL_UP;
                for (int j = 0; j < WIDTH; j++) {
                    String description = "";
                    if (listCell.get(countForCell) instanceof IProperty) {
                        description = ((Property) listCell.get(countForCell)).getCosts();
                        description = ((Property) listCell.get(countForCell)).getTipoCella().getColorCell().getColor() + description + ColorCell.NERO.getColor();
                        board.append("|").append(description).append(" ".repeat(WIDTH_CELL - 2 - description.length() + 10)).append("|");
                    } else
                        board.append("|").append(description).append(" ".repeat(WIDTH_CELL - 2)).append("|");
                    countForCell++;
                }
            } else {
                countForCell = START_COUNT_CELL_UP;
                for (int j = 0; j < WIDTH; j++) {
                    String description = "";
                    if (listCell.get(countForCell) instanceof IProperty) {
                        description = "t: " + ((Property) listCell.get(countForCell)).getTool() * (-1);
                        description += ",nH: " + ((Property) listCell.get(countForCell)).getCntHouse() + ",nHo: " + ((Property) listCell.get(countForCell)).getCntHotel();
                        description = ((Property) listCell.get(countForCell)).getTipoCella().getColorCell().getColor() + description + ColorCell.NERO.getColor();
                        board.append("|").append(description).append(" ".repeat(WIDTH_CELL - 2 - description.length() + 10)).append("|");
                    } else
                        board.append("|").append(description).append(" ".repeat(WIDTH_CELL - 2)).append("|");
                    countForCell++;                }
            }
            board.append("\n");
        }
        board.append("-".repeat(WIDTH_CELL * WIDTH)).append("\n");
        return board.toString();
    }

    // crea la linea sotto
    private String createLineOnBelowBoard(int countForCell) {
        StringBuilder board = new StringBuilder();
        board.append("-".repeat(WIDTH_CELL * WIDTH)).append("\n");
        for (int i = 0; i < HEIGHT_CELL - 2; i++) {
            // SE RIGA DEL NOME
            if (i == 0) {
                for (int j = 0; j < WIDTH; j++) {
                    board.append("|");
                    if (listCell.get(countForCell) instanceof Property) {
                        board.append(((Property) listCell.get(countForCell)).getTipoCella().getColorCell().getColor()).append(listCell.get(countForCell).getNameCell()).append(ColorCell.NERO.getColor());
                    } else {
                        board.append(listCell.get(countForCell).getNameCell());
                    }
                    int lunghezzaNome = listCell.get(countForCell).getNameCell().length();
                    board.append(" ".repeat(WIDTH_CELL - 2 - lunghezzaNome));
                    countForCell--;
                    board.append("|");
                }
            } else if (i == 1) {
                countForCell = START_COUNT_CELL_BELOW;
                for (int j = 0; j < WIDTH; j++) {
                    String description = "";
                    if (listCell.get(countForCell) instanceof IProperty) {
                        description = ((Property)listCell.get(countForCell)).getSiteCost();
                        description = ((Property) listCell.get(countForCell)).getTipoCella().getColorCell().getColor() + description + ColorCell.NERO.getColor();
                        board.append("|").append(description).append(" ".repeat(WIDTH_CELL - 2 - description.length() + 10)).append("|");
                    } else {
                        description = listCell.get(countForCell).getDescription();
                        board.append("|").append(description).append(" ".repeat(WIDTH_CELL - 2 - description.length())).append("|");
                    }
                    countForCell--;
                }
            }
            // PER I COSTI FARE UN ALTRO IF
            // PER I GIOCATORI UN ALTRO IF
            else if (i == 4) {
                countForCell = START_COUNT_CELL_BELOW;
                for (int j = 0; j < WIDTH; j++) {
                    if (!listCell.get(countForCell).getListPlayerInCell().isEmpty()) {
                        String nomi = "";
                        for (int k = 0; k < listCell.get(countForCell).getListPlayerInCell().size(); k++) {
                            nomi += listCell.get(countForCell).getListPlayerInCell().get(k).getPlayerSymbol() + " ";
                        }
                        board.append("|").append(nomi).append(" ".repeat(WIDTH_CELL - 2 - nomi.length())).append("|");
                    } else {
                        board.append("|").append(" ".repeat(WIDTH_CELL - 2)).append("|");
                    }
                    countForCell--;
                }
            } else if (i == 2) {
                countForCell = START_COUNT_CELL_BELOW;
                for (int j = 0; j < WIDTH; j++) {
                    String description = "";
                    if (listCell.get(countForCell) instanceof IProperty) {
                        description = ((Property) listCell.get(countForCell)).getCosts();
                        description = ((Property) listCell.get(countForCell)).getTipoCella().getColorCell().getColor() + description + ColorCell.NERO.getColor();
                        board.append("|").append(description).append(" ".repeat(WIDTH_CELL - 2 - description.length() + 10)).append("|");
                    } else
                        board.append("|").append(description).append(" ".repeat(WIDTH_CELL - 2)).append("|");
                    countForCell--;
                }
            } else {
                countForCell = START_COUNT_CELL_BELOW;
                for (int j = 0; j < WIDTH; j++) {
                    String description = "";
                    if (listCell.get(countForCell) instanceof IProperty) {
                        description = "t: " + ((Property) listCell.get(countForCell)).getTool() * (-1);
                        description += ",nH: " + ((Property) listCell.get(countForCell)).getCntHouse() + ",nHo: " + ((Property) listCell.get(countForCell)).getCntHotel();
                        description = ((Property) listCell.get(countForCell)).getTipoCella().getColorCell().getColor() + description + ColorCell.NERO.getColor();
                        board.append("|").append(description).append(" ".repeat(WIDTH_CELL - 2 - description.length() + 10)).append("|");
                    } else
                        board.append("|").append(description).append(" ".repeat(WIDTH_CELL - 2)).append("|");
                    countForCell--;
                }
            }
            board.append("\n");
        }
        board.append("-".repeat(WIDTH_CELL * WIDTH)).append("\n");
        return board.toString();
    }

    private String createLineOnLateralBoard(int countDx, int countSx) {
        StringBuilder board = new StringBuilder();
        for (int i = 0; i < HEIGHT; i++) {
            for (int j = 0; j < HEIGHT_CELL - 2; j++) {
                board.append("|");
                // SE PRIMA RIGA STAMPA NOME CELLA
                if (j == 0) {
                    if (listCell.get(countSx) instanceof Property) {
                        board.append(((Property) listCell.get(countSx)).getTipoCella().getColorCell().getColor()).append(listCell.get(countSx).getNameCell()).append(ColorCell.NERO.getColor());
                    } else {
                        board.append(listCell.get(countSx).getNameCell());
                    }
                    int lunghezzaNomeSx = listCell.get(countSx).getNameCell().length();
                    board.append(" ".repeat(WIDTH_CELL - 2 - lunghezzaNomeSx)).append("|").append(" ".repeat(WIDTH_CELL * (WIDTH - 2))).append("|");

                    if (listCell.get(countDx) instanceof Property) {
                        board.append(((Property) listCell.get(countDx)).getTipoCella().getColorCell().getColor()).append(listCell.get(countDx).getNameCell()).append(ColorCell.NERO.getColor());
                    } else {
                        board.append(listCell.get(countDx).getNameCell());
                    }
                    int lunghezzaNomeDx = listCell.get(countDx).getNameCell().length();
                    board.append(" ".repeat(WIDTH_CELL - 2 - lunghezzaNomeDx)).append("|\n");
                } else if (j == 1) {
                    String description = "";
                    if (listCell.get(countSx) instanceof IProperty) {
                        description = ((Property)listCell.get(countSx)).getSiteCost();
                        description = ((Property) listCell.get(countSx)).getTipoCella().getColorCell().getColor() + description + ColorCell.NERO.getColor();
                        board.append("").append(description).append(" ".repeat(WIDTH_CELL - 2 - description.length() + 10)).append("|");
                    } else {
                        description = listCell.get(countSx).getDescription();
                        board.append("").append(description).append(" ".repeat(WIDTH_CELL - 2 - description.length())).append("|");
                    }
                    board.append(" ".repeat(WIDTH_CELL * (WIDTH - 2))).append("|");

                    description = "";
                    if (listCell.get(countDx) instanceof IProperty) {
                        description = ((Property)listCell.get(countDx)).getSiteCost();
                        description = ((Property) listCell.get(countDx)).getTipoCella().getColorCell().getColor() + description + ColorCell.NERO.getColor();
                        board.append(description).append(" ".repeat(WIDTH_CELL - 2 - description.length() + 10)).append("|");
                    } else {
                        description = listCell.get(countDx).getDescription();
                        board.append(description).append(" ".repeat(WIDTH_CELL - 2 - description.length())).append("|");
                    }
                    board.append("\n");
                } else if (j == 2) {
                    String description = "";
                    if (listCell.get(countSx) instanceof IProperty) {
                        description = ((Property)listCell.get(countSx)).getCosts();
                        description = ((Property) listCell.get(countSx)).getTipoCella().getColorCell().getColor() + description + ColorCell.NERO.getColor();
                        board.append(description).append(" ".repeat(WIDTH_CELL - 2 - description.length() + 10)).append("|");
                    } else {
                        board.append(description).append(" ".repeat(WIDTH_CELL - 2)).append("|");
                    }
                    board.append(" ".repeat(WIDTH_CELL * (WIDTH - 2))).append("|");

                    description = "";
                    if (listCell.get(countDx) instanceof IProperty) {
                        description = ((Property)listCell.get(countDx)).getCosts();
                        description = ((Property) listCell.get(countDx)).getTipoCella().getColorCell().getColor() + description + ColorCell.NERO.getColor();
                        board.append(description).append(" ".repeat(WIDTH_CELL - 2 - description.length() + 10)).append("|");
                    } else {
                        board.append(description).append(" ".repeat(WIDTH_CELL - 2)).append("|");
                    }
                    board.append("\n");
                } else if (j == 3) {
                    // FARE MODIFICHE PER AGGIUNGERE COSTO...

                    String description = "";
                    if (listCell.get(countSx) instanceof IProperty) {
                        description = "t: " + ((Property) listCell.get(countSx)).getTool() * (-1);
                        description += ",nH: " + ((Property) listCell.get(countSx)).getCntHouse() + ",nHo: " + ((Property) listCell.get(countSx)).getCntHotel();
                        description = ((Property) listCell.get(countSx)).getTipoCella().getColorCell().getColor() + description + ColorCell.NERO.getColor();
                        board.append("").append(description).append(" ".repeat(WIDTH_CELL - 2 - description.length() + 10)).append("|");
                    } else
                        board.append("").append(description).append(" ".repeat(WIDTH_CELL - 2)).append("|");

                    board.append(" ".repeat(WIDTH_CELL * (WIDTH - 2)));

                    description = "";
                    if (listCell.get(countDx) instanceof IProperty) {
                        description = "t: " + ((Property) listCell.get(countDx)).getTool() * (-1);
                        description += ",nH: " + ((Property) listCell.get(countDx)).getCntHouse() + ",nHo: " + ((Property) listCell.get(countDx)).getCntHotel();
                        description = ((Property) listCell.get(countDx)).getTipoCella().getColorCell().getColor() + description + ColorCell.NERO.getColor();
                        board.append("|").append(description).append(" ".repeat(WIDTH_CELL - 2 - description.length() + 10)).append("|\n");
                    } else
                        board.append("|").append(description).append(" ".repeat(WIDTH_CELL - 2)).append("|\n");

                } else {

                    if (!listCell.get(countSx).getListPlayerInCell().isEmpty()) {
                        String nomi = "";
                        for (int k = 0; k < listCell.get(countSx).getListPlayerInCell().size(); k++) {
                            nomi += listCell.get(countSx).getListPlayerInCell().get(k).getPlayerSymbol() + " ";
                        }
                        board.append(nomi).append(" ".repeat(WIDTH_CELL - 2 - nomi.length())).append("|").append(" ".repeat(WIDTH_CELL * (WIDTH - 2))).append("|");
                    } else {
                        board.append(" ".repeat(WIDTH_CELL - 2)).append("|").append(" ".repeat(WIDTH_CELL * (WIDTH - 2))).append("|");
                    }
                    countSx--;

                    if (!listCell.get(countDx).getListPlayerInCell().isEmpty()) {
                        String nomi = "";
                        for (int k = 0; k < listCell.get(countDx).getListPlayerInCell().size(); k++) {
                            nomi += listCell.get(countDx).getListPlayerInCell().get(k).getPlayerSymbol() + " ";
                        }
                        board.append(nomi).append(" ".repeat(WIDTH_CELL - 2 - nomi.length())).append("|\n");
                    } else {
                        board.append(" ".repeat(WIDTH_CELL - 2)).append("|\n");
                    }
                    countDx++;

                }
            }
            if (i != HEIGHT - 1)
                board.append("-".repeat(WIDTH_CELL)).append(" ".repeat(WIDTH_CELL * (WIDTH - 2))).append("-".repeat(WIDTH_CELL)).append("\n");
        }
        return board.toString();
    }



}
