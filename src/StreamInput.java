import java.util.Scanner;

public class StreamInput {
    static Scanner scanner=new Scanner(System.in);

    //richiede char come input
    public char inputChar(String message){
        System.out.println(message);
        while(scanner.next().length() != 1){
            System.out.println("Error! You cannot enter more than one character. Please try again:   ");
        }
        return scanner.next().charAt(0);
    }
    //richiede int[min-max] come input
    public int inputInput(int min,int max,String message){
        System.out.println(message);
        while(!scanner.hasNextInt()){
            System.out.println("Error! No integer or between the bound has been entered. Retry: ");
            scanner.nextLine();
        }
        return scanner.nextInt();
    }

}
