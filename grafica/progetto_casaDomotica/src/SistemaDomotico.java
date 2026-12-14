import graphics.Color;
import graphics.Ellipse;

public class SistemaDomotico {
    private final int max;
    private int lampadineAttuali;
    private final Lampadina[] lampadine;
    private final Ellipse[] disegni;

    public SistemaDomotico() {
        this(100);
    }

    public SistemaDomotico(int n) {
        if (n < 1) {
            n = 100;
        }
        this.max = n;
        this.lampadine = new Lampadina[this.max];
        this.lampadineAttuali = 0;
        this.disegni = new Ellipse[this.max];
    }

    private String normalizza(String testo) {
        if (testo == null) {
            return "";
        }
        return testo.trim().toLowerCase();
    }
    private int indiceDi(String nome) {
        String target = normalizza(nome);
        for (int i = 0; i < lampadineAttuali; i++) {
            if (lampadine[i] != null && normalizza(lampadine[i].getNome()).equals(target)) {
                return i;
            }
        }
        return -1;
    }

    public boolean add(Lampadina l) {
        if (l == null || lampadineAttuali >= max) {
            return false;
        }
        if (indiceDi(l.getNome()) != -1) {
            return false;
        }
        lampadine[lampadineAttuali] = l;
        disegni[lampadineAttuali] = null;
        lampadineAttuali++;
        return true;
    }

    public Lampadina cerca(String nome) {
        int idx = indiceDi(nome);
        if (idx != -1) {
            return lampadine[idx];
        }
        return null;
    }

    public boolean rimuovi(String nome) {
        int idx = indiceDi(nome);
        if (idx == -1) {
            return false;
        }
        lampadine[idx].nascondi();
        for (int j = idx; j < lampadineAttuali - 1; j++) {
            lampadine[j] = lampadine[j + 1];
            disegni[j] = disegni[j + 1];
        }
        lampadine[lampadineAttuali - 1] = null;
        disegni[lampadineAttuali - 1] = null;
        lampadineAttuali--;
        return true;
    }

    public int getQuanteLampadine() {
        return lampadineAttuali;
    }

    public double getPotenzaAttuale() {
        double potenzaTot = 0;
        for (int i = 0; i < lampadineAttuali; i++) {
            if (lampadine[i] != null && lampadine[i].isAccesa()) {
                potenzaTot += lampadine[i].getPotenza() * (lampadine[i].getIntensita() / 100.0);
            }
        }
        return potenzaTot;
    }

    public void disegnaLampadina() {
        if (lampadineAttuali > 0) {
            int ultimo = lampadineAttuali - 1;
            disegni[ultimo] = lampadine[ultimo].disegna();
        }
    }

    public void disegnaLampadina(String nome) {
        int idx = indiceDi(nome);
        if (idx != -1) {
            disegni[idx] = lampadine[idx].disegna();
        }
    }

    public void nascondiLampadina(String nome) {
        int idx = indiceDi(nome);
        if (idx != -1) {
            lampadine[idx].nascondi();
        }
    }

    public boolean togliLampadina(String nome) {
        return this.rimuovi(nome);
    }

    public boolean aumentaPotLampadina(int valore, String nome) {
        int idx = indiceDi(nome);
        if (idx == -1) {
            return false;
        }
        lampadine[idx].aumentaPotenza(valore);
        return true;
    }

    public boolean aumentaLumLampadina(String nome) {
        int idx = indiceDi(nome);
        if (idx == -1) {
            return false;
        }
        lampadine[idx].aumentaLuminosita();
        return true;
    }

    public boolean cambiaColoreLampadina(String nome, Color colore) {
        int idx = indiceDi(nome);
        if (idx == -1) {
            return false;
        }
        lampadine[idx].cambiaColore(colore);
        return true;
    }

    public boolean accendiLampadina(String nome) {
        int idx = indiceDi(nome);
        if (idx == -1) {
            return false;
        }
        lampadine[idx].accendi();
        return true;
    }

    public boolean spegniLampadina(String nome) {
        int idx = indiceDi(nome);
        if (idx == -1) {
            return false;
        }
        lampadine[idx].spegni();
        return true;
    }

    public void accendiMultiple(String elencoNomi) {
        for (String singolo : elencoNomi.split(",")) {
            accendiLampadina(singolo);
        }
    }

    public void spegniMultiple(String elencoNomi) {
        for (String singolo : elencoNomi.split(",")) {
            spegniLampadina(singolo);
        }
    }

    public void nascondiMultiple(String elencoNomi) {
        for (String singolo : elencoNomi.split(",")) {
            nascondiLampadina(singolo);
        }
    }

    public void mostraMultiple(String elencoNomi) {
        for (String singolo : elencoNomi.split(",")) {
            disegnaLampadina(singolo);
        }
    }

    public void impostaVisibilitaSistema(boolean mostra) {
        for (int i = 0; i < lampadineAttuali; i++) {
            if (mostra) {
                disegni[i] = lampadine[i].disegna();
            } else {
                lampadine[i].nascondi();
            }
        }
    }

    @Override
    public String toString() {
        return "Sistema domotico con " + lampadineAttuali + " lampadine, su " + max + " totali";
    }
}