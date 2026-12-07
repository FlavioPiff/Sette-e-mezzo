# Sette-e-mezzo

## Descrizione del progetto

Sette e Mezzo è un gioco di carte sviluppato in Java, realizzato come progetto universitario.

Il gioco permette a un giocatore umano di sfidare il computer (CPU), che svolge il ruolo del banco, attraverso un'interfaccia grafica realizzata con Java Swing.

L'obiettivo è ottenere un punteggio il più possibile vicino a 7,5 senza superarlo.

## Regole del gioco

- Il mazzo da gioco è composto da 40 carte napoletane, suddivise in 4 semi: denari, coppe, spade e bastoni.
- Le carte dall'asso al sette hanno il valore corrispondente.
- Fante, cavallo e re valgono 0,5 punti.
- Il re di denari è la matta e permette di scegliere il proprio valore.
- Il giocatore può pescare una carta oppure fermarsi.
- La CPU gioca successivamente come banco.
- Chi supera 7,5 punti sballa e perde automaticamente.
- In caso di parità di punti, vince la CPU che è il banco.
- La partita è composta da più mani e vince chi ne conquista il maggior numero.


##Tecnologie utilizzate

- Java 17: versione di riferimento per la compilazione.
- Java Swing: realizzazione dell'interfaccia grafica.
- Maven: gestione del progetto e delle dipendenze.
- Lombok:riduzione del codice ripetitivo.


##Architettura del progetto

Il progetto utilizza il patter architetturale MVC (Model-View-Controller), che separa le responsabilità in tre livelli:

* Model: contiene le classi e la logica del gioco, comprese carte, mazzo, giocatori, mani e partita.
* View: gestisce l'interfaccia grafica e gli elementi visualizzati.
* Controller: gestisce le interazioni dell'utente, coordina il Model e aggiorna la View.

##Struttura del progetto

src/
 |________ main/
           |______ java/
           |        |
           |        |______ it/gioco/settemezzo/
           |                  |
           |                  |
           |                  |______ controller/
           |                  |
           |                  |______ model/
           |                  |
           |                  |______ view/
           |                  |
           |                  |_______ Main.java
           |                  
           |
           |____ resources/
           |        |
                    |_____ carte/
                    |
                    |______ immagine/


##Avvio del gioco

Il progetto utilizza Maven per la compilazione e la creazione del pacchetto eseguibile.

Per avviare il gioco:

1. Compilare il progetto Maven utilizzando il comando mvn clean install
2. Aprire la cartella target
3. Avviare il file settemezzo-1.0-SNAPSHOT.jar

È necessario disporre di Java 17 o versione successiva.
                    
