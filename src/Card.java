public class Card {
    private String info;
    private String message;
    private String action;
    private Object consequence;

    public Card(String info) {
        this.info = info;
        splitInfo();
    }

    public String activate(Player player, Bank bank){
        System.out.println(Color.YELLOW + "> " + message + Color.RESET);
        switch(action){
            case "paga":
                bank.receive(player, (Integer) consequence);
                return null;

            case "ricevi":
                bank.send(player, (Integer) consequence);
                return null;

            case "vai a":
                return (String) consequence;

            default:
                return null;
        }
    }

    private void splitInfo(){
        String[] infoSplit = info.split(";");
        message = infoSplit[0];
        action = infoSplit[1];

        switch(action){
            case "paga": case "ricevi":
                consequence = (Integer) Integer.parseInt(infoSplit[2]);
                break;

            case "vai a":
                consequence = (String) infoSplit[2];
        }
    }

    public Object getConsequence() {
        return consequence;
    }

}
