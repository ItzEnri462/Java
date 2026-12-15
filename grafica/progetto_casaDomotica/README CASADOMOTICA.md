# Sistema Domotico Interattivo

Un simulatore di casa intelligente che permette di gestire, configurare e visualizzare in tempo reale l'impianto di illuminazione di un'abitazione direttamente sulla sua planimetria.

---

## Cosa rappresenta il progetto

L'applicazione riproduce il funzionamento di un pannello di controllo domotico domestico. L'utente ha a disposizione una mappa grafica della casa (`Planimetria.jpg`) su cui sono posizionate le lampadine delle diverse stanze, rappresentate da cerchi colorati.

Ogni elemento visivo sulla planimetria ha un significato preciso:

* **Posizione del cerchio:** indica il punto esatto della stanza in cui è installata la lampadina.
* **Dimensione del cerchio:** è proporzionale alla **potenza** della lampadina (in Watt, da `1` a `100`). Una lampadina più potente genera un cerchio più ampio.
* **Colore del cerchio:**
    * **Grigio scuro:** la lampadina è installata e visibile sulla mappa, ma attualmente **spenta**.
    * **Giallo caldo (o altro colore scelto):** la lampadina è **accesa**. Cambiando colore è possibile simulare luci ambientali diverse (bianco freddo/ciano, rosso, verde, blu, giallo vivo).

---

## I due impianti domotici: Sistema di Default vs Sistema Secondario

Il programma permette di gestire **due impianti domotici separati e indipendenti** sulla stessa planimetria:

1. **Sistema Domotico di Default (Impianto principale della casa):**

    * Viene creato e caricato **automaticamente** all'avvio del programma leggendo le stanze, le coordinate e le potenze dal file `images/coordinateLampadine.txt`.
    * Contiene già tutte le stanze preimpostate dell'abitazione (Soggiorno1, Soggiorno2, Camera1, Camera2, Garage, Bagno, Studio, ecc.).
    * All'avvio del programma le sue lampadine sono caricate in memoria ma **nascoste** sulla planimetria: per farle comparire tutte insieme si usa l'opzione `11` (oppure l'opzione `10` per mostrarne solo alcune).

2. **Sistema Domotico Secondario (Impianto personalizzato):**

    * All'avvio **non esiste ancora** (è vuoto/non inizializzato).
    * Viene creato solo nel momento in cui scegli l'**opzione `1`** per aggiungere la prima lampadina personalizzata: il programma ti chiederà prima quante lampadine al massimo potrà contenere questo secondo impianto e poi i dati della prima luce.
    * Serve per sperimentare nuove disposizioni sulla mappa (ad esempio luci esterne, faretti aggiuntivi o un impianto alternativo) senza modificare o sovrascrivere le stanze del sistema di default.
    * Quando selezioni un'operazione (come accendere, spegnere, cambiare colore o rimuovere una lampadina), il programma ti chiede sempre su quale dei due sistemi vuoi agire: digita **`1`** per il sistema di default oppure **`2`** per quello secondario (se provi a scegliere `2` prima di averlo creato con l'opzione `1`, il programma ti avviserà che non è ancora disponibile).

---

## Come si utilizza

### 1. Avvio del programma

All'avvio si aprono automaticamente:

* **La finestra grafica** con la planimetria della casa.
* **La console testuale**, dove vengono mostrati il menu principale e le richieste di inserimento.

*(Nota: affinché il programma funzioni correttamente, nella cartella di esecuzione deve essere presente la sottocartella `images/` contenente `Planimetria.jpg` e `coordinateLampadine.txt`.)*

### 2. Regole di inserimento dei comandi

* **Scelta numerica:** digita il numero corrispondente all'azione desiderata e premi `Invio`.
* **Nomi delle lampadine:** non fanno distinzione tra maiuscole e minuscole e ignorano eventuali spazi accidentali prima o dopo il nome (scrivere `garage`, `Garage` o ` GARAGE ` produce lo stesso risultato).
* **Comandi multipli:** nelle opzioni che lo supportano (`7`, `8`, `9`, `10`), puoi inserire più nomi separati da una virgola, ad esempio:

  ```text
  Soggiorno1, Camera1, Garage
  ```

---

## Guida dettagliata alle opzioni del menu

### `1` — Aggiungi una lampadina al secondo sistema domotico

Permette di inserire una nuova lampadina nell'impianto secondario.

1. Se è la **prima volta** che usi questa opzione, il programma ti chiede il **numero massimo di lampadine** che il secondo sistema potrà gestire.
2. Inserisci la coordinata **`X`** (posizione orizzontale sulla planimetria).
3. Inserisci la coordinata **`Y`** (posizione verticale sulla planimetria).
4. Inserisci il **nome** della lampadina (non sono ammessi nomi duplicati nello stesso sistema).
5. La lampadina viene creata (con potenza predefinita di `35W`, spenta) e disegnata immediatamente sulla planimetria.

### `2` — Togli una lampadina

Rimuove definitivamente una lampadina da uno dei due impianti.

1. Scegli il sistema (`1` per default, `2` per secondario).
2. Digita il **nome** della lampadina da eliminare.
3. La lampadina sparisce dalla planimetria e viene cancellata dall'elenco del sistema scelto.

### `3` — Imposta/aumenta la potenza di una lampadina

Modifica la potenza in Watt della lampadina (valori consentiti da `1` a `100`).

1. Scegli il sistema (`1` o `2`).
2. Digita il **nome** della lampadina.
3. Inserisci il **nuovo valore di potenza** (`1`–`100`).
4. Poiché il raggio grafico dipende dalla potenza, se la lampadina era visibile sulla piantina il suo cerchio verrà ridisegnato più grande o più piccolo in base al nuovo valore.

### `4` — Aumenta la luminosità di una lampadina

Incrementa l'intensità luminosa della lampadina selezionata.

1. Scegli il sistema (`1` o `2`).
2. Digita il **nome** della lampadina.
3. La luminosità aumenta di **10 punti percentuali** (fino a un massimo del `100%`). Questo valore incide sul calcolo del consumo effettivo della lampadina.

### `5` — Cambia il colore di una lampadina

Modifica il colore della luce emessa quando la lampadina è accesa.

1. Scegli il sistema (`1` o `2`).
2. Digita il **nome** della lampadina.
3. Scegli un colore dal sottomenu numerato:
    * `1` — Giallo caldo (colore predefinito)
    * `2` — Giallo vivo
    * `3` — Bianco / Ciano
    * `4` — Rosso
    * `5` — Verde
    * `6` — Blu
4. Se la lampadina è già accesa e visibile, il cerchio sulla planimetria cambia colore all'istante.

### `6` — Leggi le informazioni di una lampadina

Mostra tutti i dettagli tecnici di una specifica lampadina nella console.

1. Scegli il sistema (`1` o `2`).
2. Digita il **nome** della lampadina.
3. Viene stampato un riepilogo completo con: **nome**, **potenza (W)**, **intensità (%)**, **stato (accesa/spenta)**, **visibilità sulla mappa (SI/NO)**, **coordinate `(X, Y)`** e **colore RGB** attuale.

### `7` — Accendi una o più lampadine

Accende le lampadine indicate.

1. Scegli il sistema (`1` o `2`).
2. Inserisci uno o più nomi separati da virgola (es. `Camera1, Camera2`).
3. Le lampadine passano allo stato **acceso** e, se visibili sulla mappa, passano dal grigio scuro al loro colore impostato.

### `8` — Spegni una o più lampadine

Spegne le lampadine indicate mantenendole comunque visibili sulla mappa.

1. Scegli il sistema (`1` o `2`).
2. Inserisci uno o più nomi separati da virgola (es. `Soggiorno1, Soggiorno2`).
3. Le lampadine passano allo stato **spento** e il loro cerchio sulla planimetria diventa **grigio scuro**.

### `9` — Nascondi una o più lampadine

Rende invisibili sulla planimetria le lampadine selezionate **senza eliminarle** dal sistema.

1. Scegli il sistema (`1` o `2`).
2. Inserisci uno o più nomi separati da virgola.
3. I rispettivi cerchi scompaiono dalla mappa, ma le lampadine restano memorizzate con il loro stato (accese/spente, colore, potenza) e possono essere fatte ricomparire in qualsiasi momento.

### `10` — Mostra una o più lampadine

Rende visibili sulla planimetria singole lampadine attualmente nascoste.

1. Scegli il sistema (`1` o `2`).
2. Inserisci uno o più nomi separati da virgola.
3. I cerchi compaiono nella loro posizione sulla mappa mostrando il colore corrispondente al loro stato attuale (acceso o spento).

### `11` — Mostra o nascondi il sistema domotico di default

Agisce come un interruttore generale di visibilità per tutte le lampadine dell'impianto principale.

* Alla prima pressione, **mostra contemporaneamente** sulla planimetria tutte le lampadine caricate dal file `coordinateLampadine.txt`.
* Alla pressione successiva, le **nasconde tutte** dalla planimetria.

### `0` — Esci

Termina l'esecuzione del programma e chiude il flusso di lettura da console.

---

## Personalizzazione dell'impianto di default (`coordinateLampadine.txt`)

Le lampadine predefinite dell'abitazione sono salvate nel file `images/coordinateLampadine.txt`. Puoi aggiungere, spostare o modificare le stanze direttamente da lì rispettando questo formato:

```text
#NomeStanza
X380
Y110
P45
-
```

* `#` indica il **nome identificativo** della lampadina.
* `X` indica la **coordinata orizzontale** sulla planimetria.
* `Y` indica la **coordinata verticale** sulla planimetria.
* `P` indica la **potenza iniziale** in Watt (da `1` a `100`; se omessa, vale `35`).
* `-` segnala la **fine del blocco** della singola lampadina prima di passare alla successiva.