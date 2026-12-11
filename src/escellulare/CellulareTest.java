package escellulare;

import java.util.Scanner;

public class CellulareTest {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Cellulare telefono = new Cellulare();

        int scelta = 0;

        while (scelta != 7) {

            System.out.println("\n--- MENU CELLULARE ---");
            System.out.println("1. Ricarica");
            System.out.println("2. Imposta tariffa");
            System.out.println("3. Chiama");
            System.out.println("4. Credito");
            System.out.println("5. Contatore chiamate");
            System.out.println("6. Azzera chiamate");
            System.out.println("7. Spegni");
            System.out.print("Scegli un'opzione: ");

            scelta = input.nextInt();

            switch (scelta) {

                case 1:
                    System.out.print("Inserisci importo (5, 10 o 25): ");
                    int importo = input.nextInt();
                    telefono.ricarica(importo);
                    break;

                case 2:
                    System.out.print("Inserisci tariffa in centesimi al minuto: ");
                    double tariffa = input.nextDouble();
                    telefono.impostaTariffa(tariffa);
                    break;

                case 3:
                    if (telefono.controlloChiamata()) {

                        System.out.print("Inserisci numero da chiamare: ");
                        String numero = input.next();

                        System.out.print("Inserisci durata in minuti: ");
                        int minuti = input.nextInt();

                        telefono.chiama(numero, minuti);

                    } else {
                        System.out.println("Impossibile chiamare: credito o tariffa non disponibili.");
                    }
                    break;

                case 4:
                    telefono.visualizzaCredito();
                    break;

                case 5:
                    telefono.visualizzaChiamate();
                    break;

                case 6:
                    telefono.azzeraChiamate();
                    break;

                case 7:
                    System.out.println("Cellulare spento.");
                    break;

                default:
                    System.out.println("Scelta non valida.");
            }
        }

        input.close();
        System.exit(0);
    }
}
