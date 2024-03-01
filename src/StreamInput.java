import java.util.Scanner;

public class StreamInput {
    static Scanner scanner = new Scanner(System.in);

    //controll sia min e max
    public int inputIntBound(String msg,int min,int max) {
        System.out.print(msg);
        int intInput;
        do {
             while (!scanner.hasNextInt()) {
                System.out.print("Error! You have to put an integer. Retry: ");
                scanner.nextLine();
             }
             intInput=scanner.nextInt();
             if(intInput<min || intInput > max)
                System.out.println("Errore! Il numero deve essere tra ("+ min + "-"+"max"+").Retry: ");
    }while (intInput<min || intInput > max);
        scanner.nextLine();
        return intInput;
    }
//controlla solo min
    public int inputIntMin(String msg,int min) {
        System.out.print(msg);
        int intInput;
        do {
            while (!scanner.hasNextInt()) {
                System.out.print("Error! You have to put an integer. Retry: ");
                scanner.nextLine();
            }
            intInput=scanner.nextInt();
            if(intInput<min)
                System.out.println("Errore! Il numero deve essere più grande di "+ min + ".Retry: ");
        }while (intInput<min);
        scanner.nextLine();
        return intInput;
    }

    public String inputStr(String msg) {
        System.out.print(msg);
        return scanner.nextLine();
    }

    public void showMenu(Player player, Dice dice) {
        int option = 0;
        System.out.println("Game's menu: ");
        System.out.println("1 - show tha balance of current player");
        System.out.println("2 - dice roll and move current player");
        System.out.print("Insert your option: ");
        do {
            option = inputInt(option);
            if (option < 1 || option > 2)
                System.out.print("Error, option has to between 1 and 2: ");
        } while (option < 1 || option > 2);
        scanner.nextLine();

    }

    // NON CANCELLARE
    public int inputInt(int tmp) {
        while(!scanner.hasNextInt()) {
            System.out.print("Error, you have to put a int. Retry: ");
            scanner.nextLine();
        }
        tmp = scanner.nextInt();
        scanner.nextLine();
        return tmp;
    }

}
