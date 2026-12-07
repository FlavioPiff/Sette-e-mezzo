package it.gioco.settemezzo.view;

import java.awt.Color; 
import java.awt.Font;
import java.awt.BorderLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;


import lombok.Getter;

/**
 * classe che rappresenta il pannello che mostra le informazioni sullo stato della partita.
 */
@Getter
public class PannelloInformazioni extends JPanel{
	
	private static final long serialVersionUID = 1L; // identificativo necessario per la serializzazione del pannello Swing
	
	private final JLabel messaggio; // utilizzo questo attributo per mostrare messaggi e risultati della mano
	
	
	/**
	 * Costruttore che crea e dispone gli attributi informativi
	 */
	public PannelloInformazioni() {
		
		setBackground(new Color(24, 90, 55)); //imposto il colore verde del tavolo
		
		setLayout(new BorderLayout()); //utilizzo BorderLayout per posizionare il messaggi al centro
		
		messaggio = new JLabel("In attesa di iniziare la partita", SwingConstants.CENTER); //creo l'attributo che mostra il messaggio iniziale della partita
		
		messaggio.setFont(new Font("Serif", Font.BOLD, 30)); // setto lo stile del messaggio , lo faccio in grassetto e gli dò una grandezza 30
		
		messaggio.setForeground(Color.WHITE);
		
		add(messaggio, BorderLayout.CENTER); //aggiungo il messaggio al centro del pannello
	}

}
