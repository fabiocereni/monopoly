public class Station extends Cell{

    public Station(Name name){
        super(name);
    }


    @Override
    protected int signValueCell() {
        return 0;
    }

}
