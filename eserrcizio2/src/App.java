package eserrcizio2.src;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Creiamo una lista di persone
        List<Persona> persone = new ArrayList<>();
        persone.add(new Persona("Marco", 30));
        persone.add(new Persona("Francesca", 25));
        persone.add(new Persona("Luca", 40));

        // Mostriamo la lista con gli indici
        System.out.println("Lista persone:");
        for (int i = 0; i < persone.size(); i++) {
            System.out.println(i + " - " + persone.get(i));
        }

        // Chiediamo quale persona modificare
        System.out.print("\n Inserisci l'indice della persona da modificare: ");
        int indice = scanner.nextInt();
        scanner.nextLine(); // pulizia buffer

        // Controllo indice valido
        if (indice < 0 || indice >= persone.size()) {
            System.out.println("Indice non valido!");
            return;
        }

        
        System.out.print("Nuovo nome: ");
        String nuovoNome = scanner.nextLine();

        System.out.print("Nuova età: ");
        int nuovaEta = scanner.nextInt();

        
        Persona p = persone.get(indice);
        p.setNome(nuovoNome);
        p.setEta(nuovaEta);

     
        System.out.println("\nLista aggiornata:");
        for (Persona persona : persone) {
            System.out.println(persona);
        }
    }
}
