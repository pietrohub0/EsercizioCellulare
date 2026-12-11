package escellulare;

import java.util.Scanner;

public class CellulareTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Cellulare mioCellulare = new Cellulare();
        int scelta;

        do {
            // Stampa del menu come richiesto dall'immagine
            System.out.println("\n-----------------------");
            System.out.println("1 Ricarica");
            System.out.println("2 Imposta tariffa");
            System.out.println("3 Chiama");
            System.out.println("4 Credito");
            System.out.println("5 Contatore chiamate");
            System.out.println("6 Azzera chiamate");
            System.out.println("7 Spegni");
            System.out.println("-----------------------");
            System.out.print("Scegli un'opzione: ");
            
            scelta = scanner.nextInt();

            switch (scelta) {
                case 1:
                    System.out.print("Inserisci l'importo da ricaricare (5, 10 o 25€): ");
                    int importo = scanner.nextInt();
                    mioCellulare.ricarica(importo);
                    break;

                case 2:
                    System.out.print("Inserisci la nuova tariffa in centesimi al minuto: ");
                    double centesimi = scanner.nextDouble();
                    mioCellulare.impostaTariffa(centesimi);
                    break;

                case 3:
                    System.out.print("Digita il numero da comporre: ");
                    String numero = scanner.next();
                    System.out.print("Inserisci i minuti di durata desiderati: ");
                    int minuti = scanner.nextInt();
                    mioCellulare.chiama(numero, minuti);
                    break;

                case 4:
                    mioCellulare.visualizzaCredito();
                    break;

                case 5:
                    mioCellulare.visualizzaChiamate();
                    break;

                case 6:
                    mioCellulare.azzeraChiamate();
                    break;

                case 7:
                    System.out.println("Spegnimento del cellulare in corso... Arrivederci!");
                    break;

                default:
                    System.out.println("Opzione non valida. Riprova.");
            }
        } while (scelta != 7);

        scanner.close();
    }
}
