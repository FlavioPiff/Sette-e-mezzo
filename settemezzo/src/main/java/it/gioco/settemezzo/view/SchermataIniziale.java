package it.gioco.settemezzo.view;

import java.awt.BorderLayout; 
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Image;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.ImageIcon;

import lombok.Getter;


/**
 * Questa classe va a rappresentare la schermata iniziale del settemezzo (Home)
 * Permette all'utente di inserire il proprio nome e scegliere se iniziare una nuova partita
 * oppure uscire dall'applicazione
 */
@Getter
public class SchermataIniziale extends JPanel{
	
	private static final long serialVersionUID = 1L; // identificativo necessario per la serializzazione del pannello Swing
	
	private final JTextField campoNome; //campo di testo nel quale l'utente inserisce il proprio nome
	private final JButton pulsanteNuovaPartita; //pulsante che verrà utilizzato per iniziare una nuova partita
	private final JButton pulsanteEsci; //pulsante che verrà utilizzato per uscire dall'applicazione
	
	
	/**
	 * Costruttore che va ad inizializzare ed orgnaizzare gli elementi
	 * grafici della Home
	 */
	public SchermataIniziale() {
		
		setBackground(new Color(24, 90 ,55)); //imposto il colore dello sfondo della schermata
		
		setLayout(new BorderLayout()); // utilizzo BorderLayout come layout principale
		
		//Creo il titolo del gioco
		JLabel titolo = new JLabel("SETTE E MEZZO", JLabel.CENTER); //testo del titolo e centratura
		titolo.setFont(new Font("Serif", Font.BOLD, 42)); // setto lo stile del titolo , lo grassetto e gli dò una grandezza 42
		titolo.setForeground(Color.WHITE); 
		
		
		//vado a creare un margine superiore per abbassare leggermente il titolo
		JPanel pannelloTitolo = new JPanel(new BorderLayout());
		pannelloTitolo.setOpaque(false);
		pannelloTitolo.setBorder(javax.swing.BorderFactory.createEmptyBorder(110, 0, 0, 0));
		
		//vado ad inserire il titolo nel pannello dedicato
		pannelloTitolo.add(titolo, BorderLayout.CENTER);
		
		
		//Aggiungo il pannello del titolo nella parte superiore
		add(pannelloTitolo, BorderLayout.NORTH);
		
		
		//Creo il pannello centrale nel quale andranno i bottoni e il campo di testo
		JPanel pannelloCentrale = new JPanel(new GridBagLayout());
		pannelloCentrale.setOpaque(false); //rendo lo sfondo del pannello trasparente
		
		//carico l'immagine decorativa dei quattro semi delle carte
		ImageIcon iconaSemi = new ImageIcon(getClass().getResource("/immagine/semi.png"));
		
		//Ridimensiono l'immagine per adattarla alla schermata iniziale
		Image immagineRidimensionata = iconaSemi.getImage().getScaledInstance(420, 140, Image.SCALE_SMOOTH);
		
		
		//Creo una JLabel che mostrerà l'immagine ridimensionata
		JLabel immagineSemi = new JLabel(new ImageIcon(immagineRidimensionata));
		
		
		
		
		//creo i vincoli  su come disporre glie elementi nella griglia
		GridBagConstraints vincoli = new GridBagConstraints();
		
		vincoli.insets = new Insets(12, 12, 12, 12); // imposto un margine esterno, cioè una spaziatura di 12 px in alto, basso, sinistra e destra
		vincoli.fill = GridBagConstraints.HORIZONTAL; // faccio in modo che i componenti possano occupare lo spazio disponibile in larghezza
		
		
		
		//Inserisco l'immagine nella prima riga, occupando entrambe le colonne della griglia
		vincoli.gridx = 0;
		vincoli.gridy = 0;
		vincoli.gridwidth = 2;
		vincoli.anchor = GridBagConstraints.CENTER;
		vincoli.fill = GridBagConstraints.NONE;
		
		
		vincoli.insets = new Insets(12, 12, 125, 12); //Aumento lo spazio sotto l'immagine
		
		
		pannelloCentrale.add(immagineSemi, vincoli);
		
		
		vincoli.insets = new Insets(12, 12, 12, 12); //lascio i bottoni e il campo di testo meno spaziato
		
		
		//Creo il testo per l'inserimento del nome
		JLabel testoNome = new JLabel("Inserisci il tuo nome:");
		testoNome.setFont(new Font("Serif", Font.PLAIN, 22)); // setto lo stile del testo per inserire il nome del giocatore e gli dò una grandezza 22
		testoNome.setForeground(Color.WHITE);
		
		
		//posiziono il messaggio per inserire il nome nella seconda riga, prima colonna
		vincoli.gridx = 0;
		vincoli.gridy = 1;
		vincoli.gridwidth = 1;
		vincoli.fill = GridBagConstraints.NONE;
		
		
		pannelloCentrale.add(testoNome, vincoli);
		
		
		campoNome = new JTextField(18);
		campoNome.setFont(new Font("Serif", Font.PLAIN, 20)); // setto lo stile del testo del nome del giocatore e gli dò una grandezza 20
		campoNome.setHorizontalAlignment(JTextField.CENTER);
		
		
		//posiziono il campo di testo per inserire il nome accanto al messaggio
		vincoli.gridx = 1;
		vincoli.gridy = 1;
		vincoli.fill = GridBagConstraints.HORIZONTAL;
		
		
		pannelloCentrale.add(campoNome, vincoli);
		
		
		//Creo il pulsante per iniziare una nuova partita
		pulsanteNuovaPartita = new JButton("Nuova Partita");
		pulsanteNuovaPartita.setFont(new Font("Serif", Font.BOLD, 18)); // setto il testo sopra al bottone, lo grassetto e gli dò una grandezza 18
		
		
		//posiziono il pulsante nella terza riga, occupando entrambe le colonne
		vincoli.gridx = 0;
		vincoli.gridy = 2;
		vincoli.gridwidth = 2;
		
		pannelloCentrale.add(pulsanteNuovaPartita, vincoli);
		
		
		
		//Creo il pulsante per uscire dall'applicazione
		pulsanteEsci = new JButton("Esci");
		pulsanteEsci.setFont(new Font("Serif", Font.BOLD, 18)); // setto il testo sopra al bottone, lo grassetto e gli dò una grandezza 18
		
		
		//posiziono il pulsante nella quarta riga, occupando entrambe le colonne
		vincoli.gridx = 0;
		vincoli.gridy = 3;
		
		
		pannelloCentrale.add(pulsanteEsci, vincoli);
		
		
		add(pannelloCentrale, BorderLayout.CENTER); //Inserisco il pannello centrale nella schermata iniziale
		
	}

}
