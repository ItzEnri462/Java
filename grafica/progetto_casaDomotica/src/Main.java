import graphics.Color;
import graphics.Picture;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

//Progetto di Torri Angela, Viotti Giulia, Lucia Enrico

public class Main {

    private static final String ELENCO_DEFAULT =
            "Soggiorno1, Soggiorno2, BagnoCamera, CabinaArmadio, Camera1, Camera2, " +
                    "Garage, Entrata, Bagno, Sgabuzzino, Studio, Cameretta, CameraOspiti";

    private static int leggiIntero(Scanner s, String messaggio) {
        System.out.println(messaggio);
        String riga = s.nextLine();
        return Integer.parseInt(riga);
    }

    private static String leggiTesto(Scanner s, String messaggio) {
        System.out.println(messaggio);
        return s.nextLine().trim();
    }

    private static void stampaRiferimentoSistema(SistemaDomotico target, SistemaDomotico sistemaDefault) {
        if (target == sistemaDefault) {
            System.out.println("Lampadine disponibili nel sistema di default:");
            System.out.println("  " + ELENCO_DEFAULT);
        } else if (target != null) {
            System.out.println("Stai operando sul secondo sistema domotico (" + target.getQuanteLampadine() + " lampadine inserite).");
        }
    }

    private static SistemaDomotico creaSistemaDefault() throws IOException {
        FileReader fr = new FileReader("images/coordinateLampadine.txt");
        BufferedReader br = new BufferedReader(fr);
        String riga;
        SistemaDomotico sDef = new SistemaDomotico();
        String nome = "";
        int x = 0;
        int y = 0;
        int p = 35;
        boolean isAggiunta = false;

        while ((riga = br.readLine()) != null) {
            if (riga.equals("-")) {
                if (!isAggiunta && !nome.isEmpty()) {
                    aggiungiLampadinaDefault(sDef, nome, x, y, p);
                    isAggiunta = true;
                }
                nome = "";
                x = 0;
                y = 0;
                p = 35;
                isAggiunta = false;
            } else if (riga.startsWith("#")) {
                nome = riga.substring(1);
                isAggiunta = false;
            } else if (riga.startsWith("X")) {
                String stringax = riga.substring(1);
                x = Integer.parseInt(stringax);
            } else if (riga.startsWith("Y")) {
                String stringaY = riga.substring(1);
                y = Integer.parseInt(stringaY);
            } else if (riga.startsWith("P")) {
                String stringap = riga.substring(1);
                p = Integer.parseInt(stringap);
            }
        }

        if (!isAggiunta && !nome.isEmpty()) {
            aggiungiLampadinaDefault(sDef, nome, x, y, p);
        }

        br.close();
        return sDef;
    }

    private static void aggiungiLampadinaDefault(SistemaDomotico sDef, String nome, int x, int y, int potenza) {
        Lampadina l = new Lampadina(nome, x, y);
        l.impostaPotenza(potenza);
        sDef.add(l);
    }

    private static SistemaDomotico scegliSistema(Scanner s, SistemaDomotico sistemaDefault, SistemaDomotico sistemaSecondario) {
        System.out.println("\nSu quale impianto vuoi lavorare?");
        System.out.println("  1 -> Sistema di default (stanze della planimetria)");
        System.out.println("  2 -> Secondo sistema domotico (lampadine personalizzate)");
        int scelta = leggiIntero(s, "Inserisci 1 o 2:");
        if (scelta == 1) {
            return sistemaDefault;
        }
        if (scelta == 2) {
            if (sistemaSecondario == null) {
                System.out.println("Il secondo sistema domotico non esiste ancora: crealo prima con l'opzione 1.");
                return null;
            }
            return sistemaSecondario;
        }
        System.out.println("Scelta non valida: inserisci 1 oppure 2.");
        return null;
    }

    private static Color scegliColore(Scanner s) {
        System.out.println("\nSeleziona il colore della luce:");
        System.out.println("  1. Giallo caldo (predefinito)");
        System.out.println("  2. Giallo vivo");
        System.out.println("  3. Bianco / Ciano");
        System.out.println("  4. Rosso");
        System.out.println("  5. Verde");
        System.out.println("  6. Blu");
        int c = leggiIntero(s, "Digita il numero del colore (1-6):");
        switch (c) {
            case 1:
                return new Color(255, 239, 148);
            case 2:
                return Color.YELLOW;
            case 3:
                return Color.CYAN;
            case 4:
                return Color.RED;
            case 5:
                return Color.GREEN;
            case 6:
                return Color.BLUE;
            default:
                System.out.println("Numero non valido: verrà impostato il giallo caldo predefinito.");
                return new Color(255, 239, 148);
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner s = new Scanner(System.in);
        Picture p = new Picture("images/Planimetria.jpg");
        p.draw();

        SistemaDomotico sistema = null;
        SistemaDomotico sistemaDefault = creaSistemaDefault();
        boolean defaultVisibile = false;
        int opzione;

        System.out.println("=== SIMULATORE IMPIANTO DOMOTICO ===");
        System.out.println("Planimetria caricata. Il sistema di default è pronto (attualmente nascosto: usa l'opzione 11 per mostrarlo).");

        do {
            String statoDefault = "NASCOSTO";
            if (defaultVisibile) {
                statoDefault = "VISIBILE";
            }
            System.out.println("11. Mostra / nascondi l'intero sistema di default (stato attuale: " + statoDefault + ")");


            System.out.println("\n--- MENU PRINCIPALE ---");
            System.out.println("1.  Aggiungi una lampadina al secondo sistema, creandolo se è nuovo");
            System.out.println("2.  Rimuovi una lampadina");
            System.out.println("3.  Imposta potenza lampadina (1-100, cambia anche la dimensione)");
            System.out.println("4.  Aumenta luminosità lampadina (+10, max 100)");
            System.out.println("5.  Cambia colore lampadina");
            System.out.println("6.  Mostra dettagli di una lampadina");
            System.out.println("7.  Accendi una o più lampadine");
            System.out.println("8.  Spegni una o più lampadine");
            System.out.println("9.  Nascondi una o più lampadine dalla planimetria");
            System.out.println("10. Mostra una o più lampadine sulla planimetria");
            System.out.println("11. Mostra / nascondi l'intero sistema di default (stato attuale: " + statoDefault + ")");
            System.out.println("0.  Esci dal programma");

            opzione = leggiIntero(s, "Scegli un'opzione dal menu:");

            switch (opzione) {
                case 1: {
                    if (sistema == null) {
                        int nLampadine = leggiIntero(s, "Secondo sistema non ancora inizializzato. Quante lampadine potrà contenere al massimo?");
                        sistema = new SistemaDomotico(nLampadine);
                    }
                    int x = leggiIntero(s, "Coordinata X sulla planimetria (es. 380):");
                    int y = leggiIntero(s, "Coordinata Y sulla planimetria (es. 230):");
                    String n = leggiTesto(s, "Nome univoco della nuova lampadina (es. Corridoio):");

                    Lampadina l = new Lampadina(n, x, y);
                    if (sistema.add(l)) {
                        sistema.disegnaLampadina();
                        System.out.println("Fatto: lampadina \"" + n + "\" aggiunta e disegnata.");
                    } else {
                        System.out.println("Operazione annullata: capienza massima raggiunta oppure nome già esistente nel secondo sistema.");
                    }
                    break;
                }
                case 2: {
                    SistemaDomotico target = scegliSistema(s, sistemaDefault, sistema);
                    if (target != null) {
                        stampaRiferimentoSistema(target, sistemaDefault);
                        String nome = leggiTesto(s, "Nome esatto della lampadina da rimuovere:");
                        if (target.togliLampadina(nome)) {
                            System.out.println("Fatto: lampadina \"" + nome + "\" rimossa.");
                        } else {
                            System.out.println("Nessuna lampadina trovata con il nome \"" + nome + "\".");
                        }
                    }
                    break;
                }
                case 3: {
                    SistemaDomotico target = scegliSistema(s, sistemaDefault, sistema);
                    if (target != null) {
                        stampaRiferimentoSistema(target, sistemaDefault);
                        String nome = leggiTesto(s, "Nome della lampadina di cui modificare la potenza:");
                        int valore = leggiIntero(s, "Nuovo valore di potenza (da 1 a 100):");
                        if (target.aumentaPotLampadina(valore, nome)) {
                            System.out.println("Fatto: potenza di \"" + nome + "\" impostata a " + valore + ".");
                        } else {
                            System.out.println("Nessuna lampadina trovata con il nome \"" + nome + "\".");
                        }
                    }
                    break;
                }
                case 4: {
                    SistemaDomotico target = scegliSistema(s, sistemaDefault, sistema);
                    if (target != null) {
                        stampaRiferimentoSistema(target, sistemaDefault);
                        String nome = leggiTesto(s, "Nome della lampadina di cui aumentare la luminosità:");
                        if (target.aumentaLumLampadina(nome)) {
                            System.out.println("Fatto: luminosità di \"" + nome + "\" aumentata di 10 (range consentito 1-100).");
                        } else {
                            System.out.println("Nessuna lampadina trovata con il nome \"" + nome + "\".");
                        }
                    }
                    break;
                }
                case 5: {
                    SistemaDomotico target = scegliSistema(s, sistemaDefault, sistema);
                    if (target != null) {
                        stampaRiferimentoSistema(target, sistemaDefault);
                        String nome = leggiTesto(s, "Nome della lampadina a cui cambiare colore:");
                        Color colore = scegliColore(s);
                        if (target.cambiaColoreLampadina(nome, colore)) {
                            System.out.println("Fatto: colore di \"" + nome + "\" aggiornato.");
                        } else {
                            System.out.println("Nessuna lampadina trovata con il nome \"" + nome + "\".");
                        }
                    }
                    break;
                }
                case 6: {
                    SistemaDomotico target = scegliSistema(s, sistemaDefault, sistema);
                    if (target != null) {
                        stampaRiferimentoSistema(target, sistemaDefault);
                        String nome = leggiTesto(s, "Nome della lampadina di cui vuoi leggere stato e dettagli:");
                        Lampadina trovata = target.cerca(nome);
                        if (trovata != null) {
                            System.out.println("Dettagli lampadina -> " + trovata);
                        } else {
                            System.out.println("Nessuna lampadina trovata con il nome \"" + nome + "\".");
                        }
                    }
                    break;
                }
                case 7: {
                    SistemaDomotico target = scegliSistema(s, sistemaDefault, sistema);
                    if (target != null) {
                        stampaRiferimentoSistema(target, sistemaDefault);
                        String nomi = leggiTesto(s, "Nome della lampadina (o più nomi separati da virgola, es. Camera1, Garage) da ACCENDERE:");
                        target.accendiMultiple(nomi);
                        System.out.println("Comando eseguito: accensione inviata per [" + nomi + "].");
                    }
                    break;
                }
                case 8: {
                    SistemaDomotico target = scegliSistema(s, sistemaDefault, sistema);
                    if (target != null) {
                        stampaRiferimentoSistema(target, sistemaDefault);
                        String nomi = leggiTesto(s, "Nome della lampadina (o più nomi separati da virgola, es. Camera1, Garage) da SPEGNERE:");
                        target.spegniMultiple(nomi);
                        System.out.println("Comando eseguito: spegnimento inviato per [" + nomi + "].");
                    }
                    break;
                }
                case 9: {
                    SistemaDomotico target = scegliSistema(s, sistemaDefault, sistema);
                    if (target != null) {
                        stampaRiferimentoSistema(target, sistemaDefault);
                        String nomi = leggiTesto(s, "Nome della lampadina (o più nomi separati da virgola) da NASCONDERE:");
                        target.nascondiMultiple(nomi);
                        System.out.println("Comando eseguito: nascondimento inviato per [" + nomi + "].");
                    }
                    break;
                }
                case 10: {
                    SistemaDomotico target = scegliSistema(s, sistemaDefault, sistema);
                    if (target != null) {
                        stampaRiferimentoSistema(target, sistemaDefault);
                        String nomi = leggiTesto(s, "Nome della lampadina (o più nomi separati da virgola) da MOSTRARE:");
                        target.mostraMultiple(nomi);
                        System.out.println("Comando eseguito: visualizzazione inviata per [" + nomi + "].");
                    }
                    break;
                }
                case 11: {
                    defaultVisibile = !defaultVisibile;
                    sistemaDefault.impostaVisibilitaSistema(defaultVisibile);
                    if (defaultVisibile) {
                        System.out.println("Sistema di default ora VISIBILE sulla planimetria.");
                    } else {
                        System.out.println("Sistema di default ora NASCOSTO dalla planimetria.");
                    }
                    break;
                }
                case 0:
                    System.out.println("Chiusura del simulatore. A presto!");
                    break;
                default:
                    System.out.println("Opzione non riconosciuta: digita un numero presente nel menu.");
                    break;
            }
        } while (opzione != 0);

        s.close();
    }
}
