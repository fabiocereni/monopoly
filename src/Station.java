public class Station extends Cell{

    private Name name;

    public Station(Name name){
        this.name=name;
    }


    @Override
    protected int signValueCell() {
        return 0;
    }

    @Override
    public String getNome() {
        return "Stazione";
    }
}
