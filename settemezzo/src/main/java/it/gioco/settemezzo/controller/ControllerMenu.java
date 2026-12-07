package it.gioco.settemezzo.controller;

import it.gioco.settemezzo.view.SchermataIniziale;

import java.awt.event.ActionEvent; //importo ActionEvent per getire gli eventi generati dai pulsanti
import java.awt.event.ActionListener; //importo ActionListener per intercettare i clic sui pulsanti

import javax.swing.JOptionPane; //importo JOptionPane per mostrare messaggi e finestre di conferma


/**
 * classe che gestisce le azioni dell'utente nella schermata iniziale.
 * Si occupa di acquisire il nome, avviare una nuova partita e gestire la richiesta di uscita dal gioco.
 */
public class ControllerMenu {

	
	private final SchermataIniziale schermataIniziale; //riferimento alla schermata iniziale dalla quale recupero i componenti grafici
	private final ControllerPrincipale controllerPrincipale; //riferimento al controller principale, al quale delego la navigazione
	
	
	
	/**
	 * 
	 * Costruisce il controller del menu e registra gli eventi dei pulsanti della schermata iniziale.
	 * 
	 * 
	 */
	public ControllerMenu(SchermataIniziale schermataIniziale, ControllerPrincipale controllerPrincipale) {
		
		this.schermataIniziale = schermataIniziale;
		this.controllerPrincipale = controllerPrincipale;
		//listener del pulsante per iniziare una nuova partita
		this.schermataIniziale.getPulsanteNuovaPartita().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) { 
				avviaNuovaPartita(); //vado a richiamare il metodo che gestisce l'avvio di una nuova partita
			}
		});
		
		//listener del pulsante per uscire dal gioco
		this.schermataIniziale.getPulsanteEsci().addActionListener(new ActionListener(){
			
			@Override
			public void actionPerformed(ActionEvent e) {
				esciDalGioco(); //vado a richiamare il metodo che gestisce l'uscita dall'applicazione
			}
		});
	}
	
	
	/**
	 * Metodo che gestisce la richiesta di avvio di una nuova partita.
	 * Controlla inoltre che il nome inserito dall'utente non sia vuoto.
	 */
	private void avviaNuovaPartita() {
		
		String nomeGiocatore = schermataIniziale.getCampoNome().getText().trim(); //vado a recuperare il nome inserito dall'utente e rimuovo gli spazi iniziali e finali
		
		if(nomeGiocatore.isEmpty()) { //controllo che il nome non sia vuoto
			
			//Vado a mostrare un messaggio di errore se l'utente non ha inserito il proprio nome
			JOptionPane.showMessageDialog(schermataIniziale, "Inserisci il tuo nome prima di iniziare la partita", "Nome mancante", JOptionPane.WARNING_MESSAGE);
			
			return; //vado ad interrompere il metodo perchè il nome non è valido
		}
		controllerPrincipale.avviaNuovaPartita(nomeGiocatore); //comunico al controller principale la richiesta da parte del giocatore di avviare una partita, passandogli il nome inserito dall'utente.
	}
	
	
	/**
	 * Metodo che gestisce la richiesta di uscita dall'applicazione
	 */
	private void esciDalGioco(){
		
		//vado a chiedere all'utente di confermare la volontà di uscire o meno dal gioco
		int scelta = JOptionPane.showConfirmDialog(schermataIniziale, "Sei sicuro di voler uscire dal gioco?", "Conferma uscita", JOptionPane.YES_NO_OPTION);
		
		if (scelta == JOptionPane.YES_OPTION) { //vado a chiudere l'applicazione solamente se l'utente conferma di voler uscire
			
			System.exit(0); //termino l'applicazione
		}
	}
	
}
