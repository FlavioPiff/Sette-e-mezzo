package it.gioco.settemezzo.view;

import java.awt.Color;


/**
 * classe che rappresenta il pannello dedicato al giocatore umano.
 * Eredita dalla classe PannelloGiocatore la strttura grafica comune
 */
public class PannelloGiocatoreUmano extends PannelloGiocatore{

	private static final long serialVersionUID = 1L; // identificativo necessario per la serializzazione del pannello Swing
	
	
	/**
	 * Costruttore che inizializza il pannello del giocatore umano
	 */
	public PannelloGiocatoreUmano() {
		
		super("Giocatore", Color.BLUE); //richiamo il costruttore della classe astratta impostando nome e colore
	}
	
}
