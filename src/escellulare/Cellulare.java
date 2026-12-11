package escellulare;


public class Cellulare {

    private double creditoDisponibile;
    private int chiamateEffettuate;
    private double tariffa;

    public void ricarica(int importo) {
        if (importo == 5 || importo == 10 || importo == 25) {
            creditoDisponibile = creditoDisponibile + importo;
            System.out.println("Ricarica effettuata!");
            System.out.println("SMS: Hai ricaricato " + importo + " euro.");
        } else {
            System.out.println("Importo non valido. Scegli 5, 10 o 25 euro.");
        }
    }

    public void impostaTariffa(double nuovaTariffa) {
        if (nuovaTariffa > 0) {
            tariffa = nuovaTariffa;
            System.out.println("Tariffa impostata a " + tariffa + " centesimi al minuto.");
        } else {
            System.out.println("Tariffa non valida.");
        }
    }

    public void chiama(String numero, int minuti) {

        if (creditoDisponibile <= 0 || tariffa <= 0) {
            System.out.println("Impossibile chiamare: credito o tariffa non disponibili.");
        } else if (minuti <= 0) {
            System.out.println("Durata della chiamata non valida.");
        } else {

            chiamateEffettuate++;

            double costo = (tariffa * minuti) / 100;

            System.out.println("Chiamata verso il numero " + numero);

            if (creditoDisponibile >= costo) {
                creditoDisponibile = creditoDisponibile - costo;
                System.out.println("Chiamata terminata.");
                System.out.println("Costo chiamata: " + costo + " euro.");
            } else {
                creditoDisponibile = 0;
                System.out.println("SMS: Chiamata interrotta per credito insufficiente.");
            }
        }
    }

    public void visualizzaCredito() {
        System.out.println("Credito disponibile: " + creditoDisponibile + " euro.");
    }

    public void visualizzaChiamate() {
        System.out.println("Chiamate effettuate: " + chiamateEffettuate);
    }

    public void azzeraChiamate() {
        chiamateEffettuate = 0;
        System.out.println("Contatore chiamate azzerato.");
    }
}
