package it.gioco.settemezzo.view;

import java.awt.BorderLayout; 
import java.awt.Color;
import java.awt.Font;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import javax.swing.SwingConstants;

import lombok.Getter;


/**
 * Classe che rappresenta il pannello principale della partita.
 * contiene e organizza i pannelli dedicati alla CPU, al giocatore, ai comandi e alle informazioni della mano
 */
@Getter
public class PannelloGioco extends JPanel{

	private static final long serialVersionUID = 1L; // identificativo necessario per la serializzazione del pannello Swing
	
	private final PannelloCPU pannelloCPU; //pannello che mostrerà le carte e il punteggio della CPU
	private final PannelloGiocatoreUmano pannelloGiocatore; //pannello che mostrerà le carte e il punteggio dell'utente
	private final PannelloComandi pannelloComandi; //pannello che conterrà i pulsanti per gestire il turno
	private final PannelloInformazioni pannelloInformazioni; //pannello che mostrerà informazioni e messaggi della partita
	private final JLabel punteggi; //mostrerà il nome e i punteggi dei partecipanti
	private final JLabel tempo; //mostrerà il tempo trascorso dall'inizio della partita
	
	
	/**
	 * Costruttore che inizializza il tavolo e organizza i suoi componenti
	 */
	public PannelloGioco() {
		
		setBackground(new Color(24, 90, 55)); //imposto il colore verde del tavolo
		
		setLayout(new BorderLayout(10, 10)); //utilizzo BorderLayout per disporre le diverse aree
		
		//creo i pannelli che compongono il tavolo da gioco
		pannelloCPU = new PannelloCPU();
		pannelloGiocatore = new PannelloGiocatoreUmano();
		pannelloComandi = new PannelloComandi();
		pannelloInformazioni = new PannelloInformazioni();
		punteggi = new JLabel("Giocatore: 0 | CPU: 0");
		tempo = new JLabel("Tempo: 00:00", SwingConstants.CENTER);
		
		
		
		//imposto il carattere bianco e in grassetto per entrambe
		punteggi.setFont(new Font("Serif", Font.BOLD, 18));
		tempo.setFont(new Font("Serif", Font.BOLD, 18));
		
		
		punteggi.setForeground(Color.WHITE);
		tempo.setForeground(Color.WHITE);
		
		
		JPanel pannelloSuperiore = new JPanel(new BorderLayout(15,0)); //creo il contenitore della fascia superiore
		
		pannelloSuperiore.setBackground(new Color(24, 90, 55)); //imposto lo sfondo verde
		
		//Creo la casella dei punteggi
		JPanel riquadroPunteggi = new JPanel();
		riquadroPunteggi.setBackground(new Color(24, 90, 55));
		riquadroPunteggi.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
		
		
		//Creo la casella del cronometro
		JPanel riquadroTempo = new JPanel();
		riquadroTempo.setBackground(new Color(24, 90, 55));
		riquadroTempo.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
		
		//Inserisco i valori nelle rispettive caselle
		riquadroPunteggi.add(punteggi);
		riquadroTempo.add(tempo);
		
		//Posiziono le due caselle ai lati della fascia superiore
		pannelloSuperiore.add(riquadroPunteggi, BorderLayout.WEST);
		pannelloSuperiore.add(riquadroTempo, BorderLayout.EAST);
		
		
		JPanel pannelloInferiore = new JPanel(new BorderLayout(10,10)); //creo il pannello inferiore che ospita giocatore e comandi
		pannelloInferiore.setOpaque(false); //rendo lo sfondo del pannello trasparente
		
		
		//Inserisco il pannello del giocatore nella parte centrale e i pulsanti nella parte inferiore
		pannelloInferiore.add(pannelloGiocatore, BorderLayout.CENTER);
		pannelloInferiore.add(pannelloComandi, BorderLayout.SOUTH);
		
		JPanel pannelloCentrale = new JPanel(new BorderLayout(10, 10)); //Creo un contenitore centrale per organizzare CPU e messaggi
		
		pannelloCentrale.setOpaque(false); //rendo trasparente lo sfondo del contenitore
		
		pannelloCentrale.add(pannelloCPU, BorderLayout.NORTH);// inserisco il pannello della CPU nella parte superiore
		
		pannelloCentrale.add(pannelloInformazioni, BorderLayout.CENTER); //inserisco i messaggi nella parte centrale
		
		
		add(pannelloSuperiore, BorderLayout.NORTH); //inserisco la fascia dei piunteggi e il cronometro in alto
		add(pannelloCentrale, BorderLayout.CENTER); //inserisco il contenitore della CPU e dei messaggi al centro
		add(pannelloInferiore, BorderLayout.SOUTH); //inserisco il giocatore e i pulsanti in basso
	}
}
