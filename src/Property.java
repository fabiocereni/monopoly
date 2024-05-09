import javax.swing.plaf.synth.SynthTextAreaUI;
import java.util.Random;
import java.util.stream.Stream;

public class Property extends Cell implements IAction{
    private final static int MIN_SITE=150;
    private final static int MAX_SITE=500;

    private final static int HOUSE_MULTIPLY=15;
    private final static int HOTEL_MULTIPLY=100;

    //tool=pedaggio,costSite=costo terreno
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
    public boolean action(Player player,StreamInput input) {//action=true => ok , false=> eliminato
        if(player==null)
            return false;
        //di nussuno
        if(playerOwner == null && input.getBoolean("Insert if do you want buy it(y/n):")){
            //ha comprato
            sell(player);
            return Bank.transfer(player,siteCost);
        }else //non compra
            return Bank.transfer(player, tool);



        //è mia == costruzione
        if(playerOwner!=null && playerOwner.equals(player)){
            //devo controllare se utente può costruire
            menuBuild(input);
            return true;
        }

        //di una persona
        return Bank.trasfer(player,playerOwner,getTool());
    }

    public void menuBuild(StreamInput input){
        int option = 0;

        do {
            System.out.println("Menu game: ");
            System.out.println("1 - build house");
            System.out.println("2 - build hotel");
            System.out.println("2 - exit");
            option = input.getInt("Insert your option: ");

            switch (option) {
                case 1://costruisco casa
                    break;
                case 2://costruisco hotel
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Not valid, Retry");
            }
        } while(option != 3);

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
