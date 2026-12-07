package it.gioco.settemezzo;

import javax.swing.SwingUtilities; //importo SwingUtilities per avviare l'interfaccia grafica nel thread corretto

import it.gioco.settemezzo.controller.ControllerPrincipale; //importo il controller principale

/**
 * Questa classe rappresenta il punto di ingresso dell'applicazione
 * Il suo compito è avviare il gioco.
 */
public class Main {

	
	/**
	 * è il metodo principale dal quale inizia l'esecuzione del programma
	 * 
	 */
	public static void main(String[] args) {
		
		//avvio la creazione dell'interfaccia grafica nel thread dedicato a Swing (EDT)
		SwingUtilities.invokeLater(new Runnable() {
			
			@Override
			public void run() {
				
				new ControllerPrincipale(); //creo il controller principale ed avvio l'applivazione
			}
			
		}); 
	}
}
