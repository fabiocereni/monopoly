import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public abstract class Cell {
    private String name;
    private double toll;
    private List<Player> players;
    private Color color;

    public Cell(String name, double toll, Color color) {
        this.name = name;
        this.toll = toll;
        this.color = color;
        players = new ArrayList<Player>();
    }

    public boolean addPlayer(Player player) {
        return players.add(player);
    }

    public boolean addPlayers(List<Player> players) {
        return this.players.addAll(players);
    }

    public boolean removePlayer(Player player) {
        return players.remove(player);
    }

    private String formatPlayerList(){
        String formattedPlayerList = "[ ";

        for(Player player : players){
            if(player.isImprisoned())
                formattedPlayerList += "" + Color.RED + player.getSymbol() + Color.RESET + " ";
            else
                formattedPlayerList += player.getSymbol() + " ";
        }
        return formattedPlayerList + "]";
    }

    public String showLine(int line){
        String out = "";
        switch (line){
            case 1:
                out += color + "|" + name;
                out += " ".repeat(22 - name.length());
                break;

            case 2:
                DecimalFormat twoDigitsFormat = new DecimalFormat();
                twoDigitsFormat.setMaximumFractionDigits(2);
                out += "|Paga " + twoDigitsFormat.format(getToll());
                out += " ".repeat(23 - out.length());
                break;

            case 3:
                out += "|";
                if(this instanceof BuildingProperty bp)
                    out += "Proprietario: " + (bp.getOwner() == null ? "banca" : bp.getOwner().getName());
                out += " ".repeat(23 - out.length());
                break;

            case 4:
                out += "|";
                if(this instanceof BuildingProperty bp)
                    out += "#Case: " + bp.getHouses() + " #Hotel: " + bp.getHotels();
                out += " ".repeat(23 - out.length());
                break;

            case 5:
                out += "|" + this.formatPlayerList();
                int span = 0;
                for (Player player : players) {
                    if(player.isImprisoned())
                        span++;
                }
                out += " ".repeat(23 - out.length() + span * 10);
                break;

            default:
                return "Error: Linea Inesistente";
        }

        return out += "|" + Color.RESET;
    }

    public String getName() {
        return name;
    }

    public double getToll() {
        return toll;
    }

    public Color getColor() {
        return color;
    }

    @Override
    public String toString() {
        String out = "_".repeat(24) + "\n";
        for (int i = 1; i < 6; i++){
            out += this.showLine(i) + "\n";
        }
        return out + "_".repeat(24);
    }
}
