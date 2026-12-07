package it.gioco.settemezzo.model;


/**
 * Questa classe rappresenta il giocatore umano (Utente che gioca al mio gioco)
 * è una sottoclasse della classe astratta Giocatore da cui eredita tutte le funzionalità comuni.
 */
public class GiocatoreUmano extends Giocatore{

	
	/**
	 * creo il giocatore umano assegnandogli il nome passato dall'utente
	 * 
	 * @param nome scelto dall'utente
	 */
	public GiocatoreUmano(String nome) {
		super(nome); //richiamo il costruttore della superclasse Giocatore
	}
}
