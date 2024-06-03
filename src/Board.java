import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Board {
    private List<Cell> cells;
    private int boardDimension;
    private int nCells;


    public Board() {
        cells = new ArrayList<Cell>(40);
    }

    //CELLE DI CUI CONOSCO LA POSIZIONE: start - stazioni - jail - goToJail - parcheggio
    public void loadBoard(int boardDimension, List<Player> players) {
        this.boardDimension = boardDimension;
        nCells = boardDimension * 2 + (boardDimension - 2) * 2;
        for (int i = 0; i < nCells * 2; i++) {
            cells.add(null);
        }

        //CELLE AGLI ANGOLI
        cells.set(0, new Start(100));
        cells.get(0).addPlayers(players);
        cells.set(boardDimension - 1, new Jail());
        cells.set((boardDimension - 1) * 2, new Parking());
        cells.set((boardDimension - 1) * 3, new GoToJail(boardDimension - 1));

        //STAZIONI
        int span = (boardDimension - 1) / 2;
        cells.set(span, new Property("Stazione SUD", this.randomTollGenerator(50, 150), Color.BLACK));
        cells.set(span * 3 , new Property("Stazione OVEST", this.randomTollGenerator(50, 150), Color.BLACK));
        cells.set(span * 5, new Property("Stazione NORD", this.randomTollGenerator(50, 150), Color.BLACK));
        cells.set(span * 7, new Property("Stazione EST", this.randomTollGenerator(50, 150), Color.BLACK));


        //TUTTE LE ALTRE CASELLE
        List<Cell> tmp = new ArrayList<>();
        tmp.add(new LuxuryTax(200));
        tmp.add(new WealthTax(10));
        tmp.add(new Property("Società Acqua Potabile", this.randomTollGenerator(50, 150), Color.BLACK));
        tmp.add(new Property("Società' Elettrica", this.randomTollGenerator(50, 150), Color.BLACK));
        tmp.add(new BuildingProperty("Vicolo Corto", this.randomTollGenerator(50, 150), Color.BROWN));
        tmp.add(new BuildingProperty("Vicolo Stretto", this.randomTollGenerator(50, 150), Color.BROWN));
        tmp.add(new BuildingProperty("Bastioni Gran Sasso", this.randomTollGenerator(50, 150), Color.LIGHT_BLUE));
        tmp.add(new BuildingProperty("Viale Monterosa", this.randomTollGenerator(50, 150), Color.LIGHT_BLUE));
        tmp.add(new BuildingProperty("Viale Vesuvio", this.randomTollGenerator(50, 150), Color.LIGHT_BLUE));
        tmp.add(new BuildingProperty("Via Accademia", this.randomTollGenerator(50, 150), Color.PINK));
        tmp.add(new BuildingProperty("Corso Ateneo", this.randomTollGenerator(50, 150), Color.PINK));
        tmp.add(new BuildingProperty("Piazza Universita'", this.randomTollGenerator(50, 150), Color.PINK));
        tmp.add(new BuildingProperty("Via Verdi", this.randomTollGenerator(50, 150), Color.GREY));
        tmp.add(new BuildingProperty("Corso Raffaello", this.randomTollGenerator(50, 150), Color.GREY));
        tmp.add(new BuildingProperty("Piazza Dante", this.randomTollGenerator(50, 150), Color.GREY));
        tmp.add(new BuildingProperty("Via Marco Polo", this.randomTollGenerator(50, 150), Color.RED));
        tmp.add(new BuildingProperty("Corso Magellano", this.randomTollGenerator(50, 150), Color.RED));
        tmp.add(new BuildingProperty("Largo Colombo", this.randomTollGenerator(50, 150), Color.RED));
        tmp.add(new BuildingProperty("Viale Costantino", this.randomTollGenerator(50, 150), Color.YELLOW));
        tmp.add(new BuildingProperty("Viale Traiano", this.randomTollGenerator(50, 150), Color.YELLOW));
        tmp.add(new BuildingProperty("Piazza Giulio Cesare", this.randomTollGenerator(50, 150), Color.YELLOW));
        tmp.add(new BuildingProperty("Via Roma", this.randomTollGenerator(50, 150), Color.GREEN));
        tmp.add(new BuildingProperty("Corso Impero", this.randomTollGenerator(50, 150), Color.GREEN));
        tmp.add(new BuildingProperty("Largo Augusto", this.randomTollGenerator(50, 150), Color.GREEN));
        tmp.add(new BuildingProperty("Viale dei Giardini", this.randomTollGenerator(50, 150), Color.BLUE));
        tmp.add(new BuildingProperty("Parco della Vittoria", this.randomTollGenerator(50, 150), Color.BLUE));
        for (int i = 0; i < 3; i++) {
            tmp.add(new Probabilities());
            tmp.add(new Unforeseen());
        }

        //MESCOLO LA LISTA
        Collections.shuffle(tmp);
        for (int i = 0; i < nCells; i++) {
            if(cells.get(i) == null){
                cells.set(i, tmp.get(0));
                tmp.remove(0);
            }
        }
    }

    public double randomTollGenerator(double min, double max) {
        return new Random().nextDouble(min, max + 1);
    }

    public void movePlayer(Player player, int oldPosition) {
        cells.get(oldPosition).removePlayer(player);
        cells.get(player.getPosition()).addPlayer(player);
    }


    public void removePlayer(Player player) {
        for (Cell cell : cells) {
            if(cell != null)
                cell.removePlayer(player);
        }
    }

    //Sbagliato, il cellAction dovrebbe stare in GAME
    public int cellAction(Player player, Bank bank, List<Card> probabilitiesDeck, List<Card> unforeseenDeck){
        Cell currentCell = cells.get(player.getPosition());
        if(currentCell instanceof  BuildingProperty bp){
            if(bp.getOwner() != null)
                bank.transfer(player, bp.getToll(), bp.getOwner());
            return 0;
        }
        if(currentCell instanceof Property property){
            bank.receive(player, property.getToll());
        }
        if(currentCell instanceof LuxuryTax luxuryTax){
            bank.receive(player, luxuryTax.getToll());
        }
        if(currentCell instanceof WealthTax wealthTax){
            bank.receive(player, wealthTax.getToll(player));
        }
        if(currentCell instanceof GoToJail goToJail){
            player.setImprisoned(true);
            int oldPosition = player.getPosition();
            player.setPosition(boardDimension - 1);
            movePlayer(player, oldPosition);
        }
        if(currentCell instanceof Probabilities || currentCell instanceof Unforeseen){
            Card drawedCard;

            if(currentCell instanceof Probabilities) {
                drawedCard = probabilitiesDeck.get(0);
                probabilitiesDeck.remove(0);
                probabilitiesDeck.add(drawedCard);
            }else{
                drawedCard = unforeseenDeck.get(0);
                unforeseenDeck.remove(0);
                unforeseenDeck.add(drawedCard);
            }
            String message = "\n|" + (currentCell instanceof Probabilities ? "PROBABILITA'" : "IMPREVISTO");
            System.out.println(Color.RED + message + Color.RESET);
            String moveTo = drawedCard.activate(player, bank);
            int newCellPosition = 0;
            if(moveTo != null){
                for (Cell cell : cells) {
                    if(cell == null)
                        continue;
                    if(cell.getName().equalsIgnoreCase((String) drawedCard.getConsequence())) {
                        if(cells.indexOf(cell) == boardDimension - 1){
                            player.setImprisoned(true);
                            int oldPosition = player.getPosition();
                            player.setPosition(boardDimension - 1);
                            movePlayer(player, oldPosition);
                            return 0;
                        }else{
                            newCellPosition = cells.indexOf(cell);
                        }
                        break;
                    }
                }
                return newCellPosition > player.getPosition() ? newCellPosition - player.getPosition() : nCells - player.getPosition() + newCellPosition;
            }
        }

        return 0;
    }

    public boolean allColorOwner(Player player, Color color){
        for (Cell cell : cells) {
            if(cell != null && cell instanceof BuildingProperty bp){
                if(bp.getColor() == color && bp.getOwner() != player)
                    return false;
            }
        }
        return true;
    }

    public boolean cleanProperties(Player player){
        if(player == null)
            return false;

        for (Cell cell : cells) {
            if(cell instanceof  BuildingProperty bp && bp.getOwner() == player){
                bp.removeAllHotels();
                bp.removeAllHouses();
                bp.setOwner(null);
            }
        }
        return true;
    }

    public Cell getCell(int index) {
        return cells.get(index);
    }

    public String showCurrentCell(int position) {
        return cells.get(position).toString();
    }

    @Override
    public String toString() {
        String out = "_".repeat(24 * boardDimension) + "\n";
        int first = nCells / 2;
        int last = first + boardDimension - 1;

        //PRIMA RIGA
        for (int row = 1; row < 6; row++) {
            for (int cell = first; cell <= last; cell++) {
                out += cells.get(cell).showLine(row);
            }
            out += "\n";
        }
        out += "_".repeat(24 * boardDimension) + "\n";

        //COPPIE DI CELLE
        for(int times = 1; times < boardDimension - 1; times++) {
            int currentFirst = first - times;
            int currentLast = last + times;
            for (int row = 1; row < 6; row++) {
                out += cells.get(currentFirst).showLine(row);
                out += " ".repeat(24 * 9);
                out += cells.get(currentLast).showLine(row) + "\n";
            }
            if(times != boardDimension - 2)
                out += "_".repeat(24) + " ".repeat(24 * (boardDimension - 2)) + "_".repeat(24) + "\n";
        }

        //ULTIMA RIGA
        first = boardDimension - 1;
        last = 0;
        out += "_".repeat(24 * boardDimension) + "\n";
        for (int row = 1; row < 6; row++) {
            for (int cell = first; cell >= last; cell--) {
                out += cells.get(cell).showLine(row);
            }
            out += "\n";
        }
        out += "_".repeat(24 * boardDimension) + "\n";

        return out;
    }
}
