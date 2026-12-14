import graphics.Color;
import graphics.Ellipse;

public class Lampadina {
    private static final Color COLORE_DEFAULT = new Color(255, 239, 148);
    private static final Color COLORE_SPENTA = Color.DARK_GRAY;

    private int potenza;
    private Color colore;
    private int intensita;
    private boolean accesa;
    private String nome;
    private int x;
    private int y;
    private int raggio;
    private Ellipse figura;
    private boolean visibile;

    private void inizializzaBase(String nome, int potenza, int x, int y) {
        if (nome != null) {
            this.nome = nome.trim();
        } else {
            this.nome = "";
        }
        this.potenza = limita(potenza, 1, 100);
        this.colore = COLORE_DEFAULT;
        this.intensita = 100;
        this.accesa = false;
        this.x = x;
        this.y = y;
        this.raggio = this.potenza * 2;
        this.visibile = false;
    }

    public Lampadina(int potenza) {
        int p = potenza;
        if (potenza < 1 || potenza > 100) {
            p = 10;
        }
        inizializzaBase("", p, 0, 0);
    }

    public Lampadina(int potenza, int x, int y) {
        int p = potenza;
        if (potenza < 1 || potenza > 100) {
            p = 10;
        }
        inizializzaBase("", p, x, y);
    }

    public Lampadina(String nome, int x, int y) {
        inizializzaBase(nome, 35, x, y);
    }

    public Lampadina(Lampadina l) {
        if (l == null) {
            inizializzaBase("", 35, 0, 0);
            return;
        }
        this.potenza = l.potenza;
        this.colore = l.colore;
        this.intensita = l.intensita;
        this.accesa = l.accesa;
        this.nome = l.nome;
        this.x = l.x;
        this.y = l.y;
        this.raggio = l.raggio;
        this.visibile = false;
    }

    private int limita(int valore, int min, int max) {
        if (valore < min) return min;
        if (valore > max) return max;
        return valore;
    }

    public String getNome() {
        return this.nome;
    }

    public int getPotenza() {
        return this.potenza;
    }

    public int getIntensita() {
        return this.intensita;
    }

    public boolean isAccesa() {
        return this.accesa;
    }

    public boolean isVisibile() {
        return this.visibile;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public Color getColore() {
        return this.colore;
    }

    public void accendi() {
        this.accesa = true;
        if (this.colore == COLORE_SPENTA) {
            this.colore = COLORE_DEFAULT;
        }
        aggiornaGrafica();
    }

    public void spegni() {
        this.accesa = false;
        aggiornaGrafica();
    }

    public void aumentaLuminosita() {
        this.intensita = limita(this.intensita + 10, 1, 100);
        aggiornaGrafica();
    }

    public void impostaPotenza(int nuovaPotenza) {
        boolean eraVisibile = this.visibile;
        this.potenza = limita(nuovaPotenza, 1, 100);
        this.raggio = this.potenza * 2;
        if (this.figura != null) {
            nascondi();
            this.figura = new Ellipse(this.x, this.y, this.raggio, this.raggio);
            if (eraVisibile) {
                mostra();
            }
        }
    }

    public void aumentaPotenza(int valore) {
        impostaPotenza(valore);
    }

    public void cambiaColore(Color c) {
        if (c != null) {
            this.colore = c;
            aggiornaGrafica();
        }
    }

    public Ellipse disegna() {
        mostra();
        return this.figura;
    }

    public void mostra() {
        if (this.figura == null) {
            this.figura = new Ellipse(this.x, this.y, this.raggio, this.raggio);
        }
        this.visibile = true;
        aggiornaGrafica();
    }

    public void nascondi() {
        if (this.figura != null && this.visibile) {
            this.figura.grow(-raggio, -raggio);
        }
        this.visibile = false;
    }

    public void nascondi(Ellipse e) {
        if (e != null) {
            e.grow(-raggio, -raggio);
        }
        if (this.figura == e) {
            this.visibile = false;
        }
    }

    private void aggiornaGrafica() {
        if (this.figura == null || !this.visibile) {
            return;
        }
        if (this.accesa) {
            this.figura.setColor(this.colore);
        } else {
            this.figura.setColor(COLORE_SPENTA);
        }
        this.figura.draw();
        this.figura.fill();
    }

    @Override
    public String toString() {
        String statoAccesa = "NO";
        if (accesa) {
            statoAccesa = "SI";
        }
        String statoVisibile = "NO";
        if (visibile) {
            statoVisibile = "SI";
        }
        return "Lampadina{" +
                "nome='" + nome + '\'' +
                ", potenza=" + potenza + "W" +
                ", intensita=" + intensita + "%" +
                ", accesa=" + statoAccesa +
                ", visibile=" + statoVisibile +
                ", posizione=(" + x + ", " + y + ")" +
                ", colore=" + colore +
                '}';
    }
}