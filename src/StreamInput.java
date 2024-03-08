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
        return input.nextLine();
    }

    public int ValidInput(int tmp, String msg, final int MIN) {
        do {
            tmp = getInt(msg);
            if (tmp < MIN)
                System.out.println("Not valid, it has to be larger than " + MIN);
        } while (tmp < MIN);
        return tmp;
    }

}
