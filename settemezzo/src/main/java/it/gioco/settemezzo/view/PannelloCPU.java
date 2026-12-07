package it.gioco.settemezzo.view;


import java.awt.Color;


/**
 * Questa classe rappresenta il pannello dedicato alla CPU.
 * Eredita dalla classe PannelloGiocatore la struttura grafica comune
 */
public class PannelloCPU extends PannelloGiocatore{

	private static final long serialVersionUID = 1L; // identificativo necessario per la serializzazione del pannello Swing
	
	
	/**
	 * costruttore che inizializza il pannello della CPU
	 */
	public PannelloCPU() {
		
		super("CPU", Color.RED); //richiamo il costruttore della classe astratta passandogli nome e colore
	}
}
