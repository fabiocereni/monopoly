public enum Color {

    MARRONE("\033[94m"),AZZURRO("\033[36m"),ROSA("\033[35m"),GRIGIO("\033[37m"),ROSSO("\033[31m"),GIALLO("\033[33m"),VERDE("\033[32m"),BLU("\033[34m"),NERO("\033[00m");

    private final String codColore;

    Color(String codColore) {
        this.codColore = codColore;
    }

    @Override
    public String toString() {
        return codColore + "";
    }
}
