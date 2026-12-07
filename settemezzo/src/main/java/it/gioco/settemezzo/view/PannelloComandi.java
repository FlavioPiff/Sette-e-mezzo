package it.gioco.settemezzo.view;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JPanel;

import lombok.Getter;


/**
 * Classe che rappresenta il pannello che contiene i pulsanti per controllare
 * il turno del giocatore.
 * 
 */
@Getter
public class PannelloComandi extends JPanel{

	private static final long serialVersionUID = 1L; // identificativo necessario per la serializzazione del pannello Swing
	
	private final JButton pulsantePesca; //il pulsante per pescare
	private final JButton pulsanteStai; //il pulsante per stare
	
	
	/**
	 * Costruttore che crea e dispone i pulsanti della partita
	 */
	public PannelloComandi() {
		
		setBackground(new Color(24, 90, 55)); //imposto il colore verde del tavolo
		
		setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10)); //imposto FlowLayout per disporre i pulsanti al centro del pannello
		
		pulsantePesca = new JButton("Pesca carta"); //valorizzo il bottone per pescare
		pulsanteStai = new JButton("Stai"); //valorizzo il bottone per stare
		
		pulsantePesca.setFont(new Font("Serif", Font.BOLD, 18)); // setto il carattere del testo del pulsante per pescare, lo grassetto e gli dò una grandezza 18
		pulsanteStai.setFont(new Font("Serif", Font.BOLD, 18)); //  setto il carattere del testo del pulsante per stare, lo grassetto e gli dò una grandezza 18
		
		add(pulsantePesca); //aggiungo il pulsante per pescare al pannello
		add(pulsanteStai); //aggiungo il pulsante per stare al pannello
	}
}
