package it.gioco.settemezzo.view;

import java.awt.BorderLayout;  
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JPanel;

import lombok.Getter;


/**
 * Questa classe astratta rappresenta la struttura comune dei pannelli dedicati ai due partecipanti
 * Contiene il nome, il punteggio e le carte di un giocatore.
 */
@Getter
public abstract class PannelloGiocatore extends JPanel{

private static final long serialVersionUID = 1L; // identificativo necessario per la serializzazione del pannello Swing
	
	private final JLabel tabellaNome; //mostra il nome del giocatore
	private final JLabel tabellaPunteggio; //mostro il punteggio del giocatore
	private final JPanel pannelloCarte; //contenitore nel quale verranno visualizzate le carte del giocatore
	
	
	/**
	 * Costruttore che inizializza la struttura comune dei pannelli
	 * 
	 * @param nome indica il nome del giocatore
	 * @param coloreNome indica il colore utilizzato per il nome del giocatore
	 */
	protected PannelloGiocatore(String nome, Color coloreNome) {
		
		setBackground(new Color(24, 90, 55)); //imposto il colore di sfondo del pannello (verde scuro)
		
		setLayout(new BorderLayout(10, 10)); //organizzo il pannello utilizzando BorderLayout
		
		tabellaNome = new JLabel(nome, JLabel.CENTER); //nome del giocatore centrato
		tabellaNome.setFont(new Font("Serif", Font.BOLD, 22)); // setto lo stile del nome del giocatore, lo grassetto e gli dò una grandezza 22
		tabellaNome.setForeground(coloreNome);
		
		tabellaPunteggio = new JLabel("Punteggio: 0"); //punteggio del giocatore
		tabellaPunteggio.setFont(new Font("Serif", Font.PLAIN, 24)); // setto lo stile del punteggio del giocatore e gli dò una grandezza 24
		tabellaPunteggio.setForeground(Color.WHITE);
		
		JPanel pannelloSuperiore = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10)); //creo un pannello superiore per nome e punteggio del giocatore
		
		pannelloSuperiore.setOpaque(false); //rendo lo sfondo del pannello trasparente
		
		//aggiungo nome e punteggio del giocatore al pannello superiore
		pannelloSuperiore.add(tabellaNome);
		pannelloSuperiore.add(tabellaPunteggio);
		
		pannelloCarte = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10)); //creo il contenitore delle carte del giocatore
		
		pannelloCarte.setBackground(new Color(232, 216, 181)); //Imposto il colore beige del riquadro
		
		pannelloCarte.setOpaque(true); //rendo lo sfondo beige
		
		//inserisco le carte nella parte superiore del pannello
		add(pannelloCarte, BorderLayout.CENTER);
		
		//inserisco nome e punteggio sotto le carte
		add(pannelloSuperiore, BorderLayout.SOUTH);
	}
}
