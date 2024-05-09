import java.util.Scanner;

public class StreamInput {

    static Scanner input = new Scanner(System.in);

    public int getInt(String msg) {
        System.out.print(msg);
        while (!input.hasNextInt()) {
            System.out.print("You have to put an int, Retry: ");
            input.nextLine();
        }
        int tmpInt = input.nextInt();
        input.nextLine();
        return tmpInt;
    }

    public String getString(String msg) {
        System.out.print(msg);
        String string = "";
        do {
            string = input.nextLine().trim();
            if (string.isEmpty())
                System.out.print("Not valid, String has to be longer than 1 character, Retry: ");
        } while (string.isEmpty());
        return string;
    }

    public int ValidInput(int tmp, String msg, final int MIN) {
        do {
            tmp = getInt(msg);
            if (tmp < MIN)
                System.out.println("Not valid, it has to be larger than " + MIN);
        } while (tmp < MIN);
        return tmp;
    }

    public boolean getBoolean(String msg){
        System.out.print(msg);
        String string = "";
        do {
            string = input.nextLine().trim();
            if (string.isEmpty())
                System.out.print("Not valid, only one character needs to be entered, Retry: ");
        } while (string.isEmpty());
        return string.equals("y");
    }
}
