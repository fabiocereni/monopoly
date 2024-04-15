public enum Name {

    VIA_TEST(Color.ROSA);

    private final Color colore;

    Name(Color colore) {
        this.colore = colore;
    }

    public String getColore() {
        return ""+colore;
    }
}
