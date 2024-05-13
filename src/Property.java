import java.util.Random;
import java.util.stream.Stream;

public class Property extends Cell implements Action, IProperty{
    private final static int MIN_SITE=150;
    private final static int MAX_SITE=500;

    private final static int MIN_COST_HOUSE=75;
    private final static int MIN_COST_HOTEL=95;
    private final static int MAX_COST_HOTEL=125;
    private final static int MAX_COST_HOUSE=175;

    private final static int HOUSE_MULTIPLY=15;
    private final static int HOTEL_MULTIPLY=100;
    private PropertyName tipoCella;

    private int tool,siteCost,costHouse,costHotel;
    private Player playerOwner = null;
    private int cntHotel=0,cntHouse=0;

    public int getTool() {
        return tool+cntHotel*HOTEL_MULTIPLY+cntHouse*HOUSE_MULTIPLY;
    }

    public Property(PropertyName tipoCella) {
        super(tipoCella);
        Random random=new Random();
        this.tipoCella = tipoCella;
        //inizializzo costi
        tool= (random.nextInt(MAX_TOOL-MIN_TOOL+1)+MIN_TOOL)*-1;
        siteCost= (random.nextInt(MAX_SITE-MIN_SITE+1)+MIN_SITE)*-1;
        costHotel=(random.nextInt(MAX_COST_HOTEL-MIN_COST_HOTEL+1)+MIN_COST_HOTEL)*-1;
        costHouse=(random.nextInt(MAX_COST_HOUSE-MIN_COST_HOUSE+1)+MIN_COST_HOUSE)*-1;
    }

    @Override
    public String getDescription() {
        return "Pay " + getTool() * -1;
    }

    public String getSiteCost(){
        if(playerOwner == null)
            return "For site pay: " + siteCost * (-1);
        else
            return "Site of: " + playerOwner.getPlayerSymbol();
    }

    public char getPlayerOwner() {
        return playerOwner.getPlayerSymbol();
    }

    public int getCostHouse() {
        return costHouse;
    }
    public int getCostHotel() {
        return costHotel;
    }
    public String getCosts() {
        return "house " + costHouse * (-1) + " hotel " + costHotel * (-1);
    }

    public boolean isFree(){
        return playerOwner==null;
    }

    public int getCntHotel() {
        return cntHotel;
    }

    public int getCntHouse() {
        return cntHouse;
    }

    @Override
    public boolean action(Player player,StreamInput input) {//action=true => ok , false=> eliminato
        if(player==null)
            return false;
        //di nessuno controllo se utente ha soldi
        if(playerOwner == null && player.getBalance()>siteCost && input.getBoolean("Insert if do you want buy it(true/false):")){
            //ha comprato
            sell(player);
            playerOwner = player;
            return Bank.transfer(player,siteCost);
        }else if(playerOwner==null) //non compra
            return Bank.transfer(player, getTool());
        //mia
        if(playerOwner.equals(player))//mia
            return menuBuild(input,player);


        //di una persona
        return Bank.transfer(player,playerOwner,getTool());
    }

    public boolean menuBuild(StreamInput input,Player playerSrc){
        int option = 0;
        do {
            System.out.println("Menu game: ");
            System.out.println("1 - build house");
            System.out.println("2 - build hotel");
            System.out.println("3 - exit");
            option = input.getInt("Insert your option: ");

            switch (option) {
                case 1://costruisco casa se ha soldi può
                    if(canBuild(playerSrc) && playerSrc.getBalance()>this.costHouse) {
                        cntHouse++;
                        return Bank.transfer(playerSrc,costHouse);
                    }
                    if(cntHouse==4){
                        System.out.println("Numero max casa raggiunto");
                        break;
                    }
                    break;
                case 2://costruisco hotel
                    if(cntHouse==4 && cntHotel==0 && playerSrc.getBalance()>this.costHotel){
                        cntHotel=1;
                        cntHouse=0;
                        return Bank.transfer(playerSrc,costHotel);
                    }
                    System.out.println("Non hai 4 case o hai già un albergo");
                    break;
                case 3:
                    return true;
                default:
                    System.out.println("Not valid, Retry");
            }
        } while(option != 3);
        return true;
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
        Bank.transfer(playerIn,siteCost);
        playerIn.addProperty(this.tipoCella.getColorCell());
        playerOwner=playerIn;
    }

    public boolean canBuild(Player playerIn){
        return false;
    }

    public void eliminatePlayer(){
        playerOwner=null;
        cntHotel=0;
        cntHouse=0;
    }

    public PropertyName getTipoCella() {
        return tipoCella;
    }
}
