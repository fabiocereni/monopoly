import java.util.Scanner;

public class StreamInput {
    static Scanner scanner = new Scanner(System.in);

    //richiede char come input
    public char inputChar(String msg){
        System.out.print(msg);
        return scanner.next().charAt(0);
    }
    public int inputInt(String msg) {
        System.out.print(msg);
        while (!scanner.hasNextInt()) {
            System.out.print("Error! You have to put an integer. Retry: ");
            scanner.nextLine();
        }
        return scanner.nextInt();
    }

    public String inputStr(String msg) {
        System.out.print(msg);
        return scanner.nextLine();
    }

    // trovare un modo migliore
    public void cleanScanner() {
        scanner.nextLine();
    }

}
