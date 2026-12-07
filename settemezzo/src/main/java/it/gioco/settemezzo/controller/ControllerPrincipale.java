package it.gioco.settemezzo.controller;

import it.gioco.settemezzo.view.FinestraPrincipale;
import it.gioco.settemezzo.view.SchermataIniziale;
import it.gioco.settemezzo.view.PannelloGioco;
import it.gioco.settemezzo.view.SchermataRiepilogo;


/**
 * Questa classe rappresenta il controller principale dell'applicazione
 * coordina le schermate, gestisce la navigazione.
 * Svolge anche il ruolo di Facade per i controller specializzati
 */
public class ControllerPrincipale {
	
	private final FinestraPrincipale finestra; // è il riferimento alla finestra principale dell'applicazione
	private final SchermataIniziale schermataIniziale;  // è il riferimento alla schermata iniziale del gioco
	private final PannelloGioco pannelloGioco; // è il riferimento al pannello principale della partita
	private final SchermataRiepilogo schermataRiepilogo; // è il riferimento alla schermata che mostra il risultato finale della partita
	private final ControllerMenu controllerMenu; //riferimento al controller che gestisce la schermata iniziale
	private ControllerPartita controllerPartita; //riferimento al controller che gestisce lo svolgimento della partita.
	private final ControllerRiepilogo controllerRiepilogo; //riferimento al controller che gestisce la schermata riepilogativa
	
	
	/**
	 * è il costruttore che inizializza la finestra e tutte le schermate dell'applicazione,
	 * registrandole nel CardLayout
	 */
	public ControllerPrincipale() {
		
		finestra = new FinestraPrincipale(); //vado a creare la finestra principale dell'applicazione
		
		schermataIniziale = new SchermataIniziale(); //creo la schermata iniziale del gioco
		
		pannelloGioco = new PannelloGioco(); //vado a creare il pannello che ospiterà l'interfaccia della partita
		
		schermataRiepilogo = new SchermataRiepilogo(); // vado a creare la schermata che mostrerà il risultato finale
		
		controllerMenu = new ControllerMenu(schermataIniziale, this); //vado a creare il controller del menu e gli passo la schermata iniziale e il controller principale
		
		controllerRiepilogo = new ControllerRiepilogo(schermataRiepilogo, this); //creo il controller che gestisce gli eventi della schermata riepilogativa
		
		finestra.getContenitorePrincipale().add(schermataIniziale, "MENU"); //aggiungo la schermata iniziale al contenitore principale
		
		finestra.getContenitorePrincipale().add(pannelloGioco, "PARTITA"); //aggiungo il pannello della partita al contenitore principale
		
		finestra.getContenitorePrincipale().add(schermataRiepilogo, "RIEPILOGO"); //vado ad aggiungere la schermata riepilogativa della partita al contenitore principale
		
		finestra.getCardLayout().show(finestra.getContenitorePrincipale(), "MENU"); //imposto la scermata iniziale come prima schermata visualizzzata
		
		finestra.setVisible(true); //in questo modo rendo visibile la finestra principale
	}
	
	
	/**
	 * Gestisce la richiesta di avvio di una nuova partita
	 * 
	 * @param nomeGiocatore è il nome inserito dall'utente nella schermata iniziale
	 */
	public void avviaNuovaPartita(String nomeGiocatore) {
		
		controllerPartita = new ControllerPartita(nomeGiocatore, pannelloGioco, this, schermataRiepilogo); //creo il controller che gestirà lo svolgimento della nuova partita
		
		finestra.getCardLayout().show(finestra.getContenitorePrincipale(), "PARTITA" ); //vado a visualizzare la schermata dedicata alla partita
		
	}
	
	
	/**
	 * metodo che mostra la schermata riepilogativa al termine della partita
	 */
	public void mostraRiepilogo() {
		
		finestra.getCardLayout().show(finestra.getContenitorePrincipale(), "RIEPILOGO"); //visualizzo la schermata di riepilogo della partita
		
	}
	
	
	/**
	 * Metodo che permette di tornare alla schermata iniziale del gioco
	 */
	public void mostraMenu() {
		
		finestra.getCardLayout().show(finestra.getContenitorePrincipale(), "MENU"); //Mostro nuovamento la schermata iniziale del gioco
		
	}
}
