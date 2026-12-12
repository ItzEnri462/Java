import graphics.Color;
import graphics.Picture;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    private static boolean IsInt(String testo) {
        if (testo == null || testo.isEmpty()) {
            return false;
        }
        int inizio = 0;
        if (testo.charAt(0) == '-' || testo.charAt(0) == '+') {
            if (testo.length() == 1) {
                return false;
            }
            inizio = 1;
        }
        for (int i = inizio; i < testo.length(); i++) {
            if (!Character.isDigit(testo.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static int leggiIntero(Scanner s, String messaggio) {
        while (true) {
            System.out.println(messaggio);
            String riga = s.nextLine().trim();
            if (IsInt(riga)) {
                return Integer.parseInt(riga);
            }
            System.out.println("Inserisci un numero intero valido.");
        }
    }

    private static String leggiTesto(Scanner s, String messaggio) {
        System.out.println(messaggio);
        return s.nextLine().trim();
    }
//
//    private static SistemaDomotico creaSistemaDefault() {
//        SistemaDomotico sDef = new SistemaDomotico(15);
//
//        aggiungiLampadinaDefault(sDef, "soggiorno", 410, 145, 35);
//        aggiungiLampadinaDefault(sDef, "tavolo", 410, 225, 30);
//        aggiungiLampadinaDefault(sDef, "cucina", 365, 290, 28);
//
//        aggiungiLampadinaDefault(sDef, "camera_sx_alto", 115, 235, 35);
//        aggiungiLampadinaDefault(sDef, "bagno_sx", 225, 205, 18);
//        aggiungiLampadinaDefault(sDef, "studio_sx", 125, 425, 25);
//        aggiungiLampadinaDefault(sDef, "camera_sx_basso", 130, 555, 35);
//
//        aggiungiLampadinaDefault(sDef, "bagno_centrale", 335, 465, 22);
//        aggiungiLampadinaDefault(sDef, "ingresso", 475, 465, 28);
//
//        aggiungiLampadinaDefault(sDef, "stanza_dx_alto", 565, 250, 24);
//        aggiungiLampadinaDefault(sDef, "salottino_dx", 695, 260, 32);
//        aggiungiLampadinaDefault(sDef, "garage", 645, 520, 40);
//
//        return sDef;
//    }

    private static SistemaDomotico creaSistemaDefault() throws IOException {
        FileReader fr = new FileReader("images/coordinateLampadine.txt");
        BufferedReader br = new BufferedReader(fr);
        String riga;
        SistemaDomotico sDef = new SistemaDomotico();
        while ((riga = br.readLine()) != null ) {
            boolean isAggiunta = false;
            while (!isAggiunta) {
                String nome = "";
                int x = 0;
                int y = 0;
                int p = 0;
                if (riga.startsWith("#")) {
                    nome = riga.substring(1);
                } else if (riga.startsWith("X")) {
                    String stringax = riga.substring(1);
                    x = Integer.parseInt(stringax);
                } else if (riga.startsWith("Y")) {
                    String stringay = riga.substring(1);
                    y = Integer.parseInt(stringay);
                } else if (riga.startsWith("P")) {
                    String stringap = riga.substring(1);
                    p = Integer.parseInt(stringap);
                } else {
                    aggiungiLampadinaDefault(sDef, nome, x, y, p);
                }
            }
        }
        return sDef;
    }

    private static void aggiungiLampadinaDefault(SistemaDomotico sDef, String nome, int x, int y, int potenza) {
        Lampadina l = new Lampadina(nome, x, y);
        l.impostaPotenza(potenza);
        sDef.add(l);
    }

    private static SistemaDomotico scegliSistema(Scanner s, SistemaDomotico sistemaDefault, SistemaDomotico sistemaSecondario) {
        int scelta = leggiIntero(s, "Digita 1 per il sistema domotico di default, 2 per quello secondario:");
        if (scelta == 1) {
            return sistemaDefault;
        }
        if (scelta == 2) {
            if (sistemaSecondario == null) {
                System.out.println("Non hai ancora creato il sistema domotico secondario!");
                return null;
            }
            return sistemaSecondario;
        }
        System.out.println("Scelta del sistema non valida.");
        return null;
    }

    private static Color scegliColore(Scanner s) {
        System.out.println("Scegli un colore:");
        System.out.println("1. Giallo caldo (default)");
        System.out.println("2. Giallo vivo");
        System.out.println("3. Bianco/Ciano");
        System.out.println("4. Rosso");
        System.out.println("5. Verde");
        System.out.println("6. Blu");
        int c = leggiIntero(s, "Numero colore:");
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
                System.out.println("Colore non valido, uso giallo vivo.");
                return Color.YELLOW;
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Picture p = new Picture("images/Planimetria.jpg");
        p.draw();

        SistemaDomotico sistema = null;
        SistemaDomotico sistemaDefault = creaSistemaDefault();
        boolean defaultVisibile = false;
        int opzione;

        do {
            System.out.println("\nOpzioni disponibili:");
            System.out.println("1. Aggiungi una lampadina al secondo sistema domotico");
            System.out.println("2. Togli una lampadina");
            System.out.println("3. Imposta/aumenta la potenza di una lampadina");
            System.out.println("4. Aumenta la luminosità di una lampadina");
            System.out.println("5. Cambia il colore di una lampadina");
            System.out.println("6. Leggi le informazioni di una lampadina");
            System.out.println("7. Accendi una o più lampadine");
            System.out.println("8. Spegni una o più lampadine");
            System.out.println("9. Nascondi una o più lampadine");
            System.out.println("10. Mostra una o più lampadine");
            System.out.println("11. Mostra o nascondi il sistema domotico di default");
            System.out.println("0. Esci");

            opzione = leggiIntero(s, "Scegli un'opzione:");

            switch (opzione) {
                case 1: {
                    if (sistema == null) {
                        int nLampadine = leggiIntero(s, "Quante lampadine al massimo ci saranno nel secondo sistema?");
                        sistema = new SistemaDomotico(nLampadine);
                    }
                    int x = leggiIntero(s, "Inserisci la coordinata X della lampadina:");
                    int y = leggiIntero(s, "Inserisci la coordinata Y della lampadina:");
                    String n = leggiTesto(s, "Inserisci il nome della lampadina:");

                    Lampadina l = new Lampadina(n, x, y);
                    if (sistema.add(l)) {
                        sistema.disegnaLampadina();
                        System.out.println("Lampadina aggiunta con successo.");
                    } else {
                        System.out.println("Impossibile aggiungere la lampadina (limite raggiunto o nome duplicato).");
                    }
                    break;
                }
                case 2: {
                    SistemaDomotico target = scegliSistema(s, sistemaDefault, sistema);
                    if (target != null) {
                        String nome = leggiTesto(s, "Inserisci il nome della lampadina da rimuovere:");
                        if (target.togliLampadina(nome)) {
                            System.out.println("Lampadina rimossa.");
                        } else {
                            System.out.println("Lampadina non trovata.");
                        }
                    }
                    break;
                }
                case 3: {
                    SistemaDomotico target = scegliSistema(s, sistemaDefault, sistema);
                    if (target != null) {
                        String nome = leggiTesto(s, "Inserisci il nome della lampadina:");
                        int valore = leggiIntero(s, "Inserisci la potenza da impostare (1-100):");
                        if (target.aumentaPotLampadina(valore, nome)) {
                            System.out.println("Potenza aggiornata.");
                        } else {
                            System.out.println("Lampadina non trovata.");
                        }
                    }
                    break;
                }
                case 4: {
                    SistemaDomotico target = scegliSistema(s, sistemaDefault, sistema);
                    if (target != null) {
                        String nome = leggiTesto(s, "Inserisci il nome della lampadina a cui aumentare la luminosità:");
                        if (target.aumentaLumLampadina(nome)) {
                            System.out.println("Hai aumentato la luminosità di 10 (max 100, min 1).");
                        } else {
                            System.out.println("Lampadina non trovata.");
                        }
                    }
                    break;
                }
                case 5: {
                    SistemaDomotico target = scegliSistema(s, sistemaDefault, sistema);
                    if (target != null) {
                        String nome = leggiTesto(s, "Inserisci il nome della lampadina:");
                        Color colore = scegliColore(s);
                        if (target.cambiaColoreLampadina(nome, colore)) {
                            System.out.println("Colore aggiornato.");
                        } else {
                            System.out.println("Lampadina non trovata.");
                        }
                    }
                    break;
                }
                case 6: {
                    SistemaDomotico target = scegliSistema(s, sistemaDefault, sistema);
                    if (target != null) {
                        String nome = leggiTesto(s, "Inserisci il nome della lampadina di cui leggere le informazioni:");
                        Lampadina trovata = target.cerca(nome);
                        if (trovata != null) {
                            System.out.println(trovata);
                        } else {
                            System.out.println("Lampadina non trovata.");
                        }
                    }
                    break;
                }
                case 7: {
                    SistemaDomotico target = scegliSistema(s, sistemaDefault, sistema);
                    if (target != null) {
                        String nomi = leggiTesto(s, "Inserisci il nome di una o più lampadine da accendere (separate da virgola):");
                        target.accendiMultiple(nomi);
                        System.out.println("Operazione di accensione completata.");
                    }
                    break;
                }
                case 8: {
                    SistemaDomotico target = scegliSistema(s, sistemaDefault, sistema);
                    if (target != null) {
                        String nomi = leggiTesto(s, "Inserisci il nome di una o più lampadine da spegnere (separate da virgola):");
                        target.spegniMultiple(nomi);
                        System.out.println("Operazione di spegnimento completata.");
                    }
                    break;
                }
                case 9: {
                    SistemaDomotico target = scegliSistema(s, sistemaDefault, sistema);
                    if (target != null) {
                        String nomi = leggiTesto(s, "Inserisci il nome di una o più lampadine da nascondere (separate da virgola):");
                        target.nascondiMultiple(nomi);
                        System.out.println("Operazione di nascondimento completata.");
                    }
                    break;
                }
                case 10: {
                    SistemaDomotico target = scegliSistema(s, sistemaDefault, sistema);
                    if (target != null) {
                        String nomi = leggiTesto(s, "Inserisci il nome di una o più lampadine da mostrare (separate da virgola):");
                        target.mostraMultiple(nomi);
                        System.out.println("Operazione di visualizzazione completata.");
                    }
                    break;
                }
                case 11: {
                    defaultVisibile = !defaultVisibile;
                    sistemaDefault.impostaVisibilitaSistema(defaultVisibile);
                    if (defaultVisibile) {
                        System.out.println("Sistema domotico di default mostrato.");
                    } else {
                        System.out.println("Sistema domotico di default nascosto.");
                    }
                    break;
                }

                case 0:
                    System.out.println("Uscita dal programma.");
                    break;
                default:
                    System.out.println("Scelta non valida.");
                    break;
            }
        } while (opzione != 0);

        s.close();
    }
}