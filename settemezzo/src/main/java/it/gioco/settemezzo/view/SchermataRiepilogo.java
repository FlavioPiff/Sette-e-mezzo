package it.gioco.settemezzo.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import lombok.Getter;


/**
 * Classe che rappresenta la schermata visualizzata al termine della partiat
 * Mostra  il risultato finale e permette di tornare al menu oppure di
 * uscire dal gioco.
 */
@Getter
public class SchermataRiepilogo extends JPanel{

	private static final long serialVersionUID = 1L; // identificativo necessario per la serializzazione del pannello Swing
	private final JLabel risultato; //mostro il risultato finale della partita
	private final JLabel vittorieGiocatore; //mostro il numero di mani vinte dal giocatore umano
	private final JLabel vittorieCPU; //mostro il numero di mani vinte dalla CPU
	private final JLabel maniGiocate; //mostro il numero totale di mani giocate
	private final JLabel durataPartita; //mostro la durata complessiva della partita
	private final JButton pulsanteMenu; //pulsante che permette di tornare al menu iniziale
	private final JButton pulsanteEsci; //pulsante che permette di uscire dal gioco
	
	
	/**
	 * costruttore che crea e dispone gli elementi della schermata riepilogativa
	 */
	public SchermataRiepilogo() {
		
		setBackground(new Color(24, 90, 55)); //imposto il colore verde del tavolo
		
		setLayout(new BorderLayout(15, 15)); //vado ad utilizzare BorderLayout per organizzare le diverse sezioni
		
		//creo il messaggio principale del risultato
		risultato = new JLabel("Risultato della partita", SwingConstants.CENTER); 
		risultato.setFont(new Font("Serif", Font.BOLD, 32)); // setto lo stile del risultato della partita, lo grassetto e gli dò una grandezza 32
		risultato.setForeground(Color.WHITE);
		
		JPanel pannelloRisultato = new JPanel(new BorderLayout()); //Creo un pannello che conterrà il risultato della partita
		
		pannelloRisultato.setOpaque(false); //rendo trasparente il pannello per mantenere visibile lo sfondo
		
		pannelloRisultato.setBorder(BorderFactory.createEmptyBorder(100, 0, 0, 0)); //Creo uno spazio superiore di 100 pixel
		
		pannelloRisultato.add(risultato, BorderLayout.CENTER); // Inserisco il risultatao al centro del pannello
		
		
		//vado a creare il pannello centrale che conterrà i punteggi, con due righe e due colonne
		JPanel pannelloPunteggi = new JPanel(new GridLayout(2, 2, 20, 20));
		pannelloPunteggi.setBorder(BorderFactory.createEmptyBorder(50, 150, 50, 150)); //imposto uno spazio interno per centrare meglio le statistiche
		pannelloPunteggi.setOpaque(false); //rendo lo sfondo del pannello trasparente
		
		vittorieGiocatore = new JLabel("Vittorie giocatore: 0", SwingConstants.CENTER); //conteggio delle vittorie dell'utente
		vittorieCPU = new JLabel("Vittorie CPU: 0", SwingConstants.CENTER); //conteggio delle vittorie della CPU
		maniGiocate = new JLabel("Mani giocate: 0", SwingConstants.CENTER); //mostro il numero di mani giocate
		durataPartita = new JLabel("Durata partita: 00:00", SwingConstants.CENTER); //mostro la durata della partita
				
		//imposto lo stile del testo dei punteggi e del tempo trascorso
		vittorieGiocatore.setFont(new Font("Serif", Font.PLAIN, 22));
		vittorieCPU.setFont(new Font("Serif", Font.PLAIN, 22));
		maniGiocate.setFont(new Font("Serif", Font.PLAIN, 22));
		durataPartita.setFont(new Font("Serif", Font.PLAIN, 22));
		
		vittorieGiocatore.setForeground(Color.WHITE);
		vittorieCPU.setForeground(Color.WHITE);
		maniGiocate.setForeground(Color.WHITE);
		durataPartita.setForeground(Color.WHITE);
		
		//Prima riga: mani giocate e durata della partita
		pannelloPunteggi.add(maniGiocate);
		pannelloPunteggi.add(durataPartita);
		
		//Seconda riga: mani vinte dal giocatore e dalla CPU
		pannelloPunteggi.add(vittorieGiocatore);
		pannelloPunteggi.add(vittorieCPU);
		
		pulsanteMenu = new JButton("Torna al menu"); //creo il pulsante per tornare al menu
		pulsanteEsci = new JButton("Esci"); //creo il pulsante per uscire dal gioco
		
		JPanel pannelloPulsanti = new JPanel(); //creo il pannello inferiore che conterrà i pulsanti
		pannelloPulsanti.setOpaque(false); //rendo lo sfondo del pannello trasparente
		
		//aggiungo i bottoni al pannello dei pulsanti
		pannelloPulsanti.add(pulsanteMenu);
		pannelloPulsanti.add(pulsanteEsci);
		
		
		//dispongo i vari pannelli nella schermata nei giusti posti
		add(pannelloRisultato, BorderLayout.NORTH);
		add(pannelloPunteggi, BorderLayout.CENTER);
		add(pannelloPulsanti, BorderLayout.SOUTH);
		
	}
}
