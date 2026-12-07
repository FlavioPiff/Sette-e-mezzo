package it.gioco.settemezzo.model;

import java.util.Objects;
import lombok.Getter;


/**
 * Questa classe gestisce una singola mano del gioco del setto e mezzo
 * Ha il compito di coordinare la distribuzione delle carte, i turni dei giocatori,
 * l'assegnazione della matta e il calcolo del vincitore
 */
public class Mano {
	
	private final GiocatoreUmano giocatoreUmano;
	private final GiocatoreCPU giocatoreCPU;
	private final Mazzo mazzo;
	@Getter
	private boolean ultimaMano; //indica se questa è l'ultima mano della partita
	@Getter
	private StatoMano stato; //Indica la fase attuale della mano.
	@Getter
	private VincitoreMano vincitore; //memorizza il vincitore della mano, una volta conclusa
	
	
	/**
	 * Costruttore della mano di gioco del sette e mezzo
	 * 
	 * @param giocatoreUmano indica l'utente che ha inserito il proprio nome
	 * @param giocatoreCPU indica il banco
	 * @param mazzo è il mazzo per la partita
	 */
	public Mano(GiocatoreUmano giocatoreUmano, GiocatoreCPU giocatoreCPU, Mazzo mazzo) {
		this.giocatoreUmano = Objects.requireNonNull(giocatoreUmano);
		this.giocatoreCPU = Objects.requireNonNull(giocatoreCPU);
		this.mazzo = Objects.requireNonNull(mazzo);
		this.stato = StatoMano.NON_INIZIATA;
		this.vincitore = null; //all'inizio della mano non è stato ancora determinato alcun vincitore
		this.ultimaMano = false;
	}
	
	
	/**
	 * Questo metodo gestisce la distribuzione iniziale delle carte ai giocatori
	 */
	public void iniziaMano() {
		
		if(stato != StatoMano.NON_INIZIATA) { //verifico che la mano non sia già stata avviata.
			throw new IllegalStateException("La mano è già stata avviata.");
		}
		
		if(mazzo.getNumeroCarteRimanenti() < 2) { // se non ci sono almeno 2 carte nel mazzo la mano si conclude
			stato = StatoMano.CONCLUSA; // la mano non può iniziare perchè non ci sono abbastanza carte
			return;
		}
		giocatoreUmano.azzeraMano(); //Azzero le carte nella mano del giocatore e anche il valora della matta
		giocatoreCPU.azzeraMano(); //Azzero le carte nella mano della CPU e anche il valora della matta
		vincitore = null; //azzero il risultato della mano precedente
		
		ultimaMano = mazzo.getNumeroCarteRimanenti() == 2; //verifico se questa è l'ultima mano della partita, le due carte disponibili verranno distribuite una a ciascun giocatore
		
		distribuisciCarta(giocatoreUmano); //Distribuisco una carta iniziale all'utente
		distribuisciCarta(giocatoreCPU); //Distribuisco una carta iniziale alla CPU
		
		stato = StatoMano.TURNO_GIOCATORE; //dopo la distrbuzione inizia il turno del giocatore
		
		if(ultimaMano == true) { //se questa è l'ultima mano verifico se il giocatore umano possiede la matta
			
			boolean mattaUmana = false;
					
			for (Carta carta : giocatoreUmano.getCarteRicevute()) { // controllo le carte in mano al giocatore umano
				if(carta.isMatta() == true) {
					mattaUmana = true;
					break;
				}
			}
			
			if(mattaUmana == false) { //se il giocatore umano non possiede la matta possiamo concludere subito la mano
				concludiMano();
			}
		}
	}
	
	
	/**
	 * Estrae una carta dal mazzo e la consegna al giocatore passato come parametro
	 * @param giocatore indica il giocatore che riceverà la carta
	 */
	private void distribuisciCarta(Giocatore giocatore) {
		Carta carta = mazzo.pescaCarta();
		giocatore.riceviCarta(carta);
		
		if (giocatore == giocatoreCPU) { //se la carta viene presa dalla CPU verifico se questa carta è la matta
			gestisciMattaCPU();
		}
	}
	
	
	/**
	 * Questo metodo permette al giocatore passato come parametro di pescare una carta
	 * durante il proprio turno.
	 * Controlla che il giocatore appartenga alla mano e che il mazzo contenga ancora carte disponibili.
	 * 
	 * @param giocatore rappresenta il giocatore che deve pescare la carta
	 */
	public void pescaCarta(Giocatore giocatore) {
		Objects.requireNonNull(giocatore); //verifichiamo che il giocatore passato non sai null, se è null lanciamo un NullPointerException
		
		if(giocatore != giocatoreUmano && giocatore != giocatoreCPU) {
			throw new IllegalArgumentException("Il giocatore non appartiene a questa mano.");
		}
		
		if(stato == StatoMano.CONCLUSA) { //in questa maniera impediamo di pescare carte quando la mano è già terminata
			throw new IllegalStateException("La mano è già conclusa");
		}
		
		if(giocatore.getValoreMatta() == null) { // con questo controllo verifico che il giocatore abbia già asssegnato un valore all'eventuale matta
			for(Carta carta : giocatore.getCarteRicevute()) { //verifico che il giocatore possieda effettivamente la matta
				if(carta.isMatta() == true) {
					throw new IllegalStateException("Devi assegnare un valore alla matta prima di pescare un'altra carta");
				}
			}
		}
		
		if(ultimaMano == true) { //nell'ultima mano non è possibile pescare altre carte
			throw new IllegalArgumentException("Non è possibile pescare altre carte nell'ultima mano");
		}
		
		if(!((stato == StatoMano.TURNO_GIOCATORE && giocatore == giocatoreUmano) || ( stato == StatoMano.TURNO_CPU && giocatore == giocatoreCPU))) {
			throw new IllegalStateException("Non è il tuno del giocatore");
		}
		
		if (mazzo.getNumeroCarteRimanenti() == 0) { //andiamo a controllare se ci sono ancora carte disponibili
			concludiMano(); // la mano viene conclusa erchè il mazzo è esaurito
			return;
		}
		distribuisciCarta(giocatore); //il giocatore pesca una carta
		
		boolean mattaDaValorizzare = false; //Verifico se il giocatore possiede una matta ancora da valorizzare
		
		//Controllo tutte le carte ricevute dal giocatore
		for(Carta carta : giocatore.getCarteRicevute()) {
			
			//vado a verificare se la carta è la matta e non ha ancora un valore assegnato
			if(carta.isMatta() == true && giocatore.getValoreMatta() == null) {
			
				
				mattaDaValorizzare = true; //segnalo che la matta deve ancora essere valorizzata
				break; //interrompo il ciclo perchè ho trovato la matta
			}
			
		}
		
		//controllo se il giocatore ha sballato, soltanto se la matta è stata valorizzata
		if (mattaDaValorizzare == false && giocatore.sballa() == true) {
			
			concludiMano(); //Concludo la mano se il punteggio supera 7,5
			
		}
	}
	
	
	/**
	 * Questo metodo assegna alla matta il valore scelto dal giocatore
	 * @param giocatore indica il giocatore che possiede la matta
	 * @param valore indica il valore scelto per la matta
	 */
	public void assegnaValoreMatta(Giocatore giocatore, double valore) {
		Objects.requireNonNull(giocatore); //verifichiamo che il giocatore passato non sai null, se è null lanciamo un NullPointerException
		
		if(giocatore != giocatoreUmano && giocatore != giocatoreCPU) {  //controllo che il giocatore passato come parametro appartenga a questa mano
			throw new IllegalArgumentException("Il giocatore non appartiene a questa mano.");
		}
		
		if(giocatore != giocatoreUmano) { //metodo che verifica il fatto che la scelta manuale del valore della matta sia riservata al solo giocatore umano
			throw new IllegalArgumentException("La CPU assegna automaticamente il valore della matta.");
		}
		
		if(stato != StatoMano.TURNO_GIOCATORE) { // con questo contrllo verifico che sia effettivamente il turno del giocatore umano
			throw new IllegalStateException("Non è il turno del giocatore umano.");
		} 
	
		boolean mattaTrovata = false; //utilizzo questa variabile per controllare che il giocatore possieda la matta
		
		for (Carta carta : giocatore.getCarteRicevute()) {
			if(carta.isMatta() == true) {
				mattaTrovata = true;
				break;
			} 
		}
		
		if (mattaTrovata == false) {
			throw new IllegalStateException("Il giocatore non possiede la matta.");
		}
		
		giocatore.impostaValoreMatta(valore); //assegno il valore scelto alla matta
		
		if(ultimaMano == true || giocatore.sballa()) { //se questa è l'ultima mano o il giocatore sballa allora concludiamo la mano
			concludiMano();
		}
			
	}
	
	
	/**
	 * Questo metodo controlla se la CPU possiede la matta e non l'ha ancora valorizzata e in caso la 
	 * possegga e non l'ha valorizzata allora le fa scegliere automaticamente il valore
	 */
	private void gestisciMattaCPU() {
		
		if(giocatoreCPU.getValoreMatta() != null) { //nel caso in cui la CPU ha già assegnato un valore alla matta non deve ripetere ancora l'operazione
			return;
		}
		
		for(Carta carta : giocatoreCPU.getCarteRicevute()) { //scorro tutte le carte nella mano della CPU
			
			if(carta.isMatta() == true) { //controllo se tra le carte della CPU c'è la matta
				
				giocatoreCPU.scegliValoreMatta(); //faccio scegliere automaticamente il valore della matta alla CPU
				return; //interrompo il metodo dopo aver gestito la valorizzazione della matta
			}
		}
	}
	
	
	/**
	 * Metodo che conclude il turno del giocatore umano e passa il controllo alla CPU
	 */
	public void concludiTurnoGiocatore() {
		
		if(giocatoreUmano.getValoreMatta() == null) { // con questo controllo verifico che l'eventuale matta del giocatore sia stata valorizzata
			for(Carta carta : giocatoreUmano.getCarteRicevute()) { //controllo se il gioctore possiede una matta
				if(carta.isMatta() == true) {
					throw new IllegalStateException("Devi assegnare un valore alla matta prima di fermarti");
				}
			}
		}
		
		if(stato == StatoMano.TURNO_GIOCATORE) { //vado a controllare che sia effettivamente il turno del giocatore umano
			stato = StatoMano.TURNO_CPU; //passo il turno alla CPU
		} else {
			throw new IllegalStateException("Non è il turno del giocatore umano.");
		}
	}
	
	
	/**
	 * Con questo metodo gestisco il turno della CPU, questa pesca finchè non raggiunge
	 * il punteggio del giocatore umano oppure supera 7,5
	 */
	public void eseguiTurnoCPU() {
		
		if (stato != StatoMano.TURNO_CPU) { //vado a verificare che sia il turno della CPU
			throw new IllegalStateException("Non è il turno della CPU");
		}
		
		if(ultimaMano == true) { //gestiamo il caso in cui rimangono 2 carte per l'ultimo turno
			throw new IllegalStateException("Il turno della CPU non è previsto nell'ultima mano");
		}
		
		if (giocatoreUmano.sballa() == true) { // se l'utente ha sballato allora la CPU ha vinto
			concludiMano();
			return;
		}
		
		while(giocatoreCPU.decidiSePescare(giocatoreUmano.calcolaPunteggio())) { //la CPU continua a pescare finchè il suo punteggio è inferiore a quello dell'utente
			
			if(mazzo.getNumeroCarteRimanenti() == 0) { //nel caso in cui il mazzo è esaurito concludiamo la mano
				concludiMano();
				return;
			}
			
			pescaCarta(giocatoreCPU); //la CPU pesca una carta
			
			if(stato == StatoMano.CONCLUSA) {
				return;
			}
		}
		
		concludiMano(); //la CPU va a terminare il proprio turno
	}
	
	
	/**
	 * Questo metodo conclude la mano e memorizza il giocatore vincitore
	 */
	public void concludiMano() { //imposta lo stato della mano come CONCLUSA e memorizza il giocatore vincitore
		
		if (stato == StatoMano.NON_INIZIATA || stato == StatoMano.CONCLUSA) { //controllo che verifica che la mano sia stata avviata e non sia già conclusa
			throw new IllegalStateException("La mano non può essere conclusa nello stato attuale");
		}
		
		if(giocatoreUmano.getValoreMatta() == null) { // con questo controllo verifico se il giocatore umano possiede una matta non ancora valorizzata
			for(Carta carta : giocatoreUmano.getCarteRicevute()) {
				if(carta.isMatta() == true) {
					throw new IllegalStateException("La matta del giocatore deve essere valorizzata prima di concludere la mano");
				}
			}
		}
		
		vincitore = determinaVincitore(); //andiamo a determinare e memorizzare il vincitore della mano
		stato = StatoMano.CONCLUSA; //andiamo ad impostare lo stato della mano come conclusa
	}
	
	
	/**
	 * Metodo che determina il vincitore della mano confrontando i punteggi
	 * del giocatore umano e della CPU
	 * @return il vincitore della mano
	 */
	private VincitoreMano determinaVincitore() {
		
		if(giocatoreUmano.sballa() == true) { // se il giocatore umano ha sballato allora vince la CPU
			return VincitoreMano.CPU;
		}
		
		if(giocatoreCPU.sballa() == true) { // se la CPU ha sballato allora vince il giocatore umano
			return VincitoreMano.GIOCATORE;
		}
		
		//recupero i punteggi dei due giocatori
		double punteggioUmano = giocatoreUmano.calcolaPunteggio(); 
		double punteggioCPU = giocatoreCPU.calcolaPunteggio();
		
		if(punteggioCPU >= punteggioUmano) { //in caso di pareggio di punteggio vince la CPU
			return VincitoreMano.CPU;
		}
		
		return VincitoreMano.GIOCATORE; //nel caso in cui il punteggio dell'utente è maggiore allora l'utente vince
	}
		
}
