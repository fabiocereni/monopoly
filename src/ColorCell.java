public enum ColorCell {

    MARRONE("\033[94m", 2), AZZURRO("\033[36m", 3), ROSA("\033[35m",3),
    GRIGIO("\033[37m",3), ROSSO("\033[31m",3), GIALLO("\033[33m",3),
    VERDE("\033[32m",3), BLU("\033[34m",2), NERO("\033[00m", 10);

    private final String color;
    private final int numProprietaDiQuelColore;

    ColorCell(String color, int numProprietaDiQuelColore) {
        this.color = color;
        this.numProprietaDiQuelColore = numProprietaDiQuelColore;
    }

    public String getColor() {
        return color;
    }

    public int getNumProprietaDiQuelColore() {
        return numProprietaDiQuelColore;
    }
}
