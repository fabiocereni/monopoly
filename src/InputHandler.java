import java.util.Scanner;

public class InputHandler {
    private Scanner scanner = new Scanner(System.in);


    public String playerName(int counter) {
        System.out.println("|------------------------------------------------------------------|");
        System.out.print("> Player " + counter + ", inserisci il tuo nome: ");
        String name = scanner.nextLine();
        while (name == null || name.isEmpty()) {
            System.out.print("> Player " + counter + ", il tuo nome non può essere vuoto! Reinserisci il tuo nome: ");
            name = scanner.nextLine();
        }

        return name.isEmpty() ? "Player " + counter : name;
    }

    public char playerSymbol(String name) {
        System.out.print("> Bene " + name + ", ora scegli il tuo simbolo: ");
        char symbol = '\0';
        String input = scanner.nextLine();
        if(!input.isEmpty())
            symbol = input.charAt(0);

        while ((symbol < 'a' || symbol > 'z') && (symbol < 'A' || symbol > 'Z')) {
            System.out.print("> Mi dispiace " + name + ", ma sono accettati simboli dalla 'a' alla 'z'! Prova con un altro simbolo: ");
            input = scanner.nextLine();
            if(!input.isEmpty())
                symbol = input.charAt(0);
        }

        return symbol;
    }

    public int askPlayerChoice() {
        System.out.println("| Inserisci la tua scelta: ");
        while (!scanner.hasNextInt()) {
            System.out.print("> Errore! Reinserisci: ");
            scanner.nextLine();
        }
        return scanner.nextInt();
    }

    public void askForInput(boolean cleanTwice){
        if(cleanTwice)
            scanner.nextLine();

        scanner.nextLine();
    }

    public boolean askDualChoice(){
        System.out.println("|Inserisci 'si' oppure 'no' per effettuare la tua scelta: ");
        scanner.nextLine();

        String choice = scanner.nextLine();
        boolean loop = true;
        do {
            if (choice.equalsIgnoreCase("si") || choice.equalsIgnoreCase("no")){
                loop = false;
            }else {
                System.out.println("> Errore! Reinserisci: ");
                choice = scanner.nextLine();
            }
        }while(loop);

        return choice.equalsIgnoreCase("si");
    }

    public int askInt(int min, int max){
        System.out.println("|Inserisci un numero compreso tra " + min + " e " + max + " (estremi compresi): ");
        int out;
        do {
            while (!scanner.hasNextInt()) {
                System.out.println("> Devi inserire un numero! Reinserisci");
                scanner.nextLine();
            }
            out = scanner.nextInt();
            if (out < min || out > max) {
                System.out.println("> Numero non compreso nell'intervallo! Reinserisci: ");
                scanner.nextLine();
            }
        }while (out < min || out > max);

        return out;
    }

    public void close(){
        scanner.close();
    }
}
