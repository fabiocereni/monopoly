import java.util.Random;

public class BuildingProperty extends Property {
    private Player owner;

    private int propertyPrice;
    private int housePrice;
    private int hotelPrice;

    private int houses;
    private int hotels;

    public BuildingProperty(String name, double toll, Color color) {
        super(name, toll, color);
        owner = null;
        propertyPrice = new Random().nextInt(150, 501);
        housePrice = new Random().nextInt(75, 126);
        hotelPrice = new Random().nextInt(95, 176);

        houses = 0;
        hotels = 0;
    }

    public void addHouse(){
        houses++;
    }

    public void addHotel(){
        hotels++;
    }

    public void removeAllHouses(){
        houses = 0;
    }

    public void removeAllHotels(){
        hotels = 0;
    }

    @Override
    public double getToll() {
        return super.getToll() + houses * 15 + hotels * 100;
    }

    public int getPropertyPrice() {
        return propertyPrice;
    }

    public Player getOwner() {
        return owner;
    }

    public void setOwner(Player owner) {
        this.owner = owner;
    }

    public int getHouses() {
        return houses;
    }

    public int getHotels() {
        return hotels;
    }

    public int getHousePrice() {
        return housePrice;
    }

    public int getHotelPrice() {
        return hotelPrice;
    }
}
