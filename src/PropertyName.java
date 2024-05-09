public enum PropertyName {

    //26
    SOCIETA_ACQUA_POTABILE(ColorCell.NERO), SOCIETA_ELETTRICITA(ColorCell.NERO),
    VICOLO_CORTO(ColorCell.MARRONE), VICOLO_STRETTO(ColorCell.MARRONE),
    BASTIONI_GRAN_SASSO(ColorCell.AZZURRO), VIALE_MONTEROSA(ColorCell.AZZURRO), VIALE_VESUVIO(ColorCell.AZZURRO),
    VIA_ACCADEMIA(ColorCell.ROSA), CORSO_ATENEO(ColorCell.ROSA), PIAZZA_UNIVERSITA(ColorCell.ROSA),
    VIA_VERDI(ColorCell.GRIGIO), CORSO_RAFFAELLO(ColorCell.GRIGIO), PIAZZA_DANTE(ColorCell.GRIGIO),
    VIA_MARCO_POLO(ColorCell.ROSSO), CORSO_MAGELLANO(ColorCell.ROSSO), LARGO_COLOMBO(ColorCell.ROSSO),
    VIALE_COSTANTINO(ColorCell.GIALLO), VIALE_TRAIANO(ColorCell.GIALLO), PIAZZA_GIULIO_CESARE(ColorCell.GIALLO),
    VIA_ROMA(ColorCell.VERDE), CORSO_IMPERO(ColorCell.VERDE), LARGO_AUGUSTO(ColorCell.VERDE),
    VIALE_DEI_GIARDINI(ColorCell.BLU), PARCO_DELLA_VITTORIA(ColorCell.BLU),
    A(ColorCell.NERO), B(ColorCell.NERO);

    private final ColorCell typeCell;

    PropertyName(ColorCell typeCell) {
        this.typeCell = typeCell;
    }

    public ColorCell getTypeCell() {
        return typeCell;
    }

}
