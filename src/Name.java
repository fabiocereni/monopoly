public enum Name {

    GO(Color.NERO),PARKING(Color.NERO),LUXORY_TAX(Color.NERO),PERCENTAGE_TAX(Color.NERO),//tolgo 4
    STAZIONE_NORD(Color.NERO), STAZIONE_SUD(Color.NERO), STAZIONE_OVEST(Color.NERO),STAZIONE_EST(Color.NERO),//togliere nell'array
    SOCIETA_ACQUA_POTABILE(Color.NERO), SOCIETA_ELETTRICITA(Color.NERO),
    VICOLO_CORTO(Color.MARRONE), VICOLO_STRETTO(Color.MARRONE),
    BASTIONI_GRAN_SASSO(Color.AZZURRO), VIALE_MONTEROSA(Color.AZZURRO), VIALE_VESUVIO(Color.AZZURRO),
    VIA_ACCADEMIA(Color.ROSA), CORSO_ATENEO(Color.ROSA), PIAZZA_UNIVERSITA(Color.ROSA),
    VIA_VERDI(Color.GRIGIO), CORSO_RAFFAELLO(Color.GRIGIO), PIAZZA_DANTE(Color.GRIGIO),
    VIA_MARCO_POLO(Color.ROSSO), CORSO_MAGELLANO(Color.ROSSO), LARGO_COLOMBO(Color.ROSSO),
    VIALE_COSTANTINO(Color.GIALLO), VIALE_TRAIANO(Color.GIALLO), PIAZZA_GIULIO_CESARE(Color.GIALLO),
    VIA_ROMA(Color.VERDE), CORSO_IMPERO(Color.VERDE), LARGO_AUGUSTO(Color.VERDE),
    VIALE_DEI_GIARDINI(Color.BLU), PARCO_DELLA_VITTORIA(Color.BLU);

    private final Color colore;

    Name(Color colore) {
        this.colore = colore;
    }

    public String getColore() {
        return ""+colore;
    }

    @Override
    public String toString() {
        return getColore() + super.toString();
    }
}
