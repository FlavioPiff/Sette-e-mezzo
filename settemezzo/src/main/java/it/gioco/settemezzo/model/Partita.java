package it.gioco.settemezzo.model;

import lombok.Getter;

/**
 * Questa classe gestisce l'intera partita del sette e mezzo.
 * Ha il compito di creare il mazzo, gestire le mani e registrare
 * le vittorie del giocatore umano e della CPU
 */
public class Partita {

	private final Mazzo mazzo; //mazzo utilizzato durante tutta la partita
	@Getter
	private final GiocatoreUmano giocatoreUmano; //giocatore umano che partecipa alla partita (utente)
	@Getter
	private final GiocatoreCPU giocatoreCPU; //CPU che rappresenta il banco
	@Getter
	private Mano manoCorrente; //mano attualmente gestita durante la partita
	@Getter
	private int vittorieGiocatore; //numero di mani vinte dal giocatore umano
	@Getter
	private int vittorieCPU; //numero di mani vinte dalla CPU
	@Getter
	private int maniGiocate; //numero totale di mani concluse e registrate
	@Getter
	private boolean partitaTerminata; //valore che indica se la partita è terminata
	private boolean risultatoManoRegistrato; //va ad indicare se il risultato della mano corrente è già stato registrato, evitando che la stessa mano venga conteggiata più volte
	
	
	/**
	 * Costruttore che crea una nuova partita inizializzando il mazzo e creando i due partecipanti
	 * 
	 * @param nomeGiocatore indica il nome scelto dall'utente
	 */
	public Partita(String nomeGiocatore) {
		this.mazzo = new Mazzo(); //creo il mazzo che verrà utilizzato per la partita
		this.mazzo.creaMazzo(); //genero le 40 carte del mazzo
		this.mazzo.mescola(); //mescolo il mazzo una sola volta
		
		this.giocatoreUmano = new GiocatoreUmano(nomeGiocatore); //creo il giocatore umano con il nome scelto dall'utente
		this.giocatoreCPU = new GiocatoreCPU(); //creo il giocatore CPU (banco)
		//inizializzo a 0 entrambe le vittorie dei due partecipanti
		this.vittorieGiocatore = 0; //inizializzo a zero il numero delle mani vinte dal giocatore
		this.vittorieCPU = 0; //inizializzo a zero il numero delle mani vinte dalla CPU
		this.maniGiocate = 0; //inizializzo a zero il numero delle mani giocate
		this.partitaTerminata = false; //setto false perchè la partita non è ancora terminata
		this.risultatoManoRegistrato = false; //all'inizio della partita non è ancora stato registrato alcun risltato.
	}
	
	
	/**
	 * Avviamo la partita iniziando la prima mano
	 */
	public void iniziaPartita() {
		
		if(partitaTerminata == true) { //verifico che la partita non sia già terminata
			throw new IllegalStateException("La partita è già terminata");
		}
		
		if(manoCorrente != null) { //verifico che la partita non sia già stata avviata
			throw new IllegalStateException("La partita è già stata avviata");
		}
		
		manoCorrente = new Mano(giocatoreUmano, giocatoreCPU, mazzo); //creo la prima mano passandogli i partecipanti e il mazzo per la partita.
		
		manoCorrente.iniziaMano(); //avvio la distribuzione delle carte iniziali
		
		if(manoCorrente.getStato() == StatoMano.CONCLUSA) { //Se non è stato possibile iniziare la mano allora la partita è terminata
			partitaTerminata = true;
		}
	}
	
	
	/**
	 * Registro il risultato della mano appena conclusa e aggiorno
	 * il conteggio delle vittorie dei due partecipanti
	 */
	public void registraRisultatoMano() {
		
		if (manoCorrente == null) { //verifico che esiste una mano corrente
			throw new IllegalStateException("Non esiste una mano da registrare");
		}
		
		if (manoCorrente.getStato() != StatoMano.CONCLUSA) { //verifico che la mano sia stata conclusa 
			throw new IllegalStateException("La mano non è ancora conclusa");
		}
		
		if (risultatoManoRegistrato == true) { //evito di registrare più volte il risultato della stessa mano
			throw new IllegalStateException("Il risultato della mano è già stato registrato");
		}
		
		if(manoCorrente.getVincitore() == null) { //verifico che la mano abbia effettivamente un vincitore
			throw new IllegalStateException("Il vincitore della mano non è stato determinato");
		}
		
		VincitoreMano vincitore = manoCorrente.getVincitore(); //vado a recuperare il vincitore determinato dalla classe Mano
		
		maniGiocate++; //incremento il umero delle mani concluse e registrate
		
		//vado ad aggiornare il cnteggio delle vittorie
		if(vincitore == VincitoreMano.GIOCATORE) {
			vittorieGiocatore++;
		} else if(vincitore == VincitoreMano.CPU) {
			vittorieCPU++;
		}
		
		risultatoManoRegistrato = true; //segno il risultato della mano come già registrato
		
		if (mazzo.getNumeroCarteRimanenti() < 2) { // se non ci sono abbastanza carte per una nuoca mano allora la partita termina
			partitaTerminata = true;
		}
	}
	
	
	/**
	 * Avvia una nuova mano se la partita non è ancora terminata e nel
	 * mazzo sono rimaste almeno due carte.
	 */
	public void iniziaNuovaMano() {
		
		if(partitaTerminata == true) { //vado a verificare che la partita sia ancora attiva
			throw new IllegalStateException("La partita è già terminata");
		}
		
		if(risultatoManoRegistrato != true) { //verifico che il risultato della mano precedente sia stato registrato
			throw new IllegalStateException("Il risultato della mano precedente non è stato registrato");
		}
		
		if (mazzo.getNumeroCarteRimanenti() < 2) { // se sono rimaste meno di due carte nel mazzo allora non si può iniziare una nuova mano
			partitaTerminata = true;
			return;
		}
		
		manoCorrente = new Mano(giocatoreUmano, giocatoreCPU, mazzo); //creo una nuova mano utilizzando sempre lo stesso mazzo e gli stessi giocatori
		
		risultatoManoRegistrato = false; //preparo il sistema per registrare il risultato della nuova mano
		
		manoCorrente.iniziaMano(); //inizio la nuova mano e distribuisco le carte iniziali
		
	}
	
	
	/**
	 * Determina il vincitore complessivo della partita andando
	 * a confrontare il numero di mani vinte dai due partecipanti
	 * 
	 * @return il risultato della partita: vittoria dell'utente, vittoria della CPU oppure pareggio tra giocatori
	 */
	public RisultatoPartita determinaVincitorePartita() {
		
		if(partitaTerminata != true) { //bisogna che la partita sia terminata prima di poter determinare il vincitore
			throw new IllegalStateException("La partita non è ancora terminata");
		}
		
		if(vittorieGiocatore > vittorieCPU) { // se il giocatore umano ha vinto più mani allora l'utente vince la partita
			return RisultatoPartita.GIOCATORE;
		}
		
		if(vittorieCPU > vittorieGiocatore) { // se la CPU ha vinto più mani allora la CPU vince la partita
			return RisultatoPartita.CPU;
		}
		return RisultatoPartita.PAREGGIO; //se entrambi i giocatori hanno vinto lo stesso numero di mani allora la partita è in pareggio
	}
}
