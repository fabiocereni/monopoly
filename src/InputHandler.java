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
        char symbol = scanner.nextLine().charAt(0);

        while (symbol < 'a' || symbol > 'z') {
            System.out.print("> Mi dispiace " + name + ", ma sono accettati simboli dalla 'a' alla 'z'! Prova con un altro simbolo: ");
            symbol = scanner.nextLine().charAt(0);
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

    public void close(){
        scanner.close();
    }
}
