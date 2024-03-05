public class Cell {

    private CellType name;
    private final int cost;

    public Cell(CellType name, int cost) {
        this.name = name == null ? CellType.TOLL: name;
        this.cost = cost;
    }

    public char[][] cellGenerator(Player[] symbolPlayer){
        char[][] cellVisualizer = new char[][]{{'-','-','-','-','-','-','-','-','-','-','-','-','-','-','-','-','-','-','-','-','-','-','-','-'},
                                               {'|',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ','|'},
                                               {'|',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ','|'},
                                               {'|',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ','|'},
                                               {'|',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ','|'},
                                               {'|',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ',' ','|'},
                                               {'-','-','-','-','-','-','-','-','-','-','-','-','-','-','-','-','-','-','-','-','-','-','-','-'}};

        addWords(cellVisualizer, splitWords(name.toString()), 1);
        if(cost < 0)
            addWords(cellVisualizer, splitWords("Pay " + (cost * -1) + " CHF"), 2);
        else
            addWords(cellVisualizer, splitWords("Receive " + cost + " CHF"), 2);

        for (int i = 0; i < symbolPlayer.length; i++) {
            addWords(cellVisualizer, splitWords(symbolPlayer[i].getSymbol() + ""), 5);
        }
        return cellVisualizer;
    }

    public boolean addWords(char[][] cell, char[] words, int row){
        if(cell == null || words == null || row < 1 || row > 5)
            return false;

        for(int i = 1; i < cell[row].length; i++){
            if(i > words.length)
                break;
            cell[row][i] = words[i-1];
        }

        return true;
    }

    public char[] splitWords(String words){
        char[] splittedWords = new char[words.length()];

        for(int i = 0; i < words.length(); i++){
            splittedWords[i] = words.charAt(i);
        }

        return splittedWords;
    }

}
