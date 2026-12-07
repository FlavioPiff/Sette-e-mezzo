package it.gioco.settemezzo.view;

import java.awt.CardLayout;
import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JPanel;

import lombok.Getter;


/**
 * Questa classe rappresenta la finestra principale del gioco settemezzo
 * Contiene tutte le schermate dell'applicazione
 * permette di passare da una schermata all'altra
 */
@Getter
public class FinestraPrincipale extends JFrame {
	
	private static final long serialVersionUID = 1L; // identificativo necessario per la serializzazione del pannello Swing
	private final CardLayout cardLayout; // gestisce la visualizzazione delle diverse schermate
	private final JPanel contenitorePrincipale; // è il contenitore principale nel quale vengono inserite le schermate
	
	
	/**
	 * Costruttore che inizializza la finestra principale
	 */
	public FinestraPrincipale() {
		
		setTitle("Sette e Mezzo"); //imposto il titolo della finestra
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //imposto cosa succede quando l'utente chiude la finestra
		
		setPreferredSize(new Dimension(1200, 800)); // vado a definire le dmensioni iniziali della finestra
		
		cardLayout = new CardLayout(); //vado a creare il layout che permette di alternare le schermate
		
		contenitorePrincipale = new JPanel(cardLayout); //creo il contenitore principale utilizzando CardLayout
		
		add(contenitorePrincipale); //inserisco il contenitore principale nella finestra
		
		pack(); //vado ad adattare la finestra alle dimensione dei componenti
		
		setLocationRelativeTo(null); //piazzo la finestra al centro dello schermo
		
		setResizable(false); //faccio in modo da impedire all'utente di modificare le dimensioni della finestra
		
		
	}

}
