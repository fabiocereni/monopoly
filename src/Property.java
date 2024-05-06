import java.util.Random;

public class Property extends Cell{
    private final static int MIN_SITE=150;
    private final static int MAX_SITE=500;

    private final static int HOUSE_MULTIPLY=15;
    private final static int HOTEL_MULTIPLY=100;

    private int tool,siteCost;
    private Player playerOwner;
    private int cntHotel=0,cntHouse=0;

    private int getTool() {
        return tool+cntHotel*HOTEL_MULTIPLY+cntHouse*HOUSE_MULTIPLY;
    }

    public Property(String name){
        super(name);
        Random random=new Random();
        tool= random.nextInt(MIN_TOOL,MAX_TOOL+1)*(-1);
        siteCost= random.nextInt(MIN_SITE,MAX_SITE+1)*(-1);
    }


    @Override
    protected void action(Player player) {
        if(player==null)
            return;
        //verifico se puo acquistarla e chiedo
        if(playerOwner==null){ //&&domandaAcquistato
            //se vuole acquistare
            //return
        }
        //ha un proprietario
        if(getTool()>player.getBalance()){//da solo soldi che ha
            double tmpTool=player.getBalance();
            player.setBalance(getTool());
            playerOwner.setBalance(tmpTool*(-1));
            return;
        }
//ciao
        player.setBalance(getTool());
        playerOwner.setBalance(getTool()*(-1));
    }

    @Override
    public String getDescription() {
        return "Pay"+getTool();
    }



    public String getSiteCost(){
        if(playerOwner==null)
            return "For site pay:"+siteCost;
        else
            return "Site of:"+playerOwner.getPlayerName();
    }

    public void sell(Player playerIn){
        if(playerIn==null)
            return;
        //controllo se il player ha abbastanza soldi
        if(playerIn.getBalance()<siteCost){
            System.out.println("non hai abbastanza soldi!");
            return;
        }
        //vendo
        playerIn.setBalance(siteCost);
        playerOwner=playerIn;
    }

    public void eliminatePlayer(){
        playerOwner=null;
        cntHotel=0;
        cntHouse=0;
    }
}
