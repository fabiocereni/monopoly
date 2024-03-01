import java.util.Scanner;

public class StreamInput {
    static Scanner scanner = new Scanner(System.in);

    //richiede char come input
    public char inputChar(String msg){
        System.out.print(msg);
        char charIn= scanner.next().charAt(0);
        scanner.nextLine();
        return charIn;
    }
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
    public int inputIntBound(String msg,int min) {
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

}
