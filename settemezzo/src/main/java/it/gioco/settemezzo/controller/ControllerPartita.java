package it.gioco.settemezzo.controller;

import it.gioco.settemezzo.model.Partita; //importo la classe del Model che gestisce la partita 
import it.gioco.settemezzo.model.RisultatoPartita;
import it.gioco.settemezzo.model.Carta; //importo la classe per identificare le carte recuperate dal Model
import it.gioco.settemezzo.model.Mano;
import it.gioco.settemezzo.model.StatoMano;
import it.gioco.settemezzo.model.VincitoreMano;
import it.gioco.settemezzo.model.GiocatoreCPU;

import it.gioco.settemezzo.view.PannelloGioco; //vado ad importare il pannello grafico della partita
import it.gioco.settemezzo.view.CartaGrafica; //importo questa classe per creare la loro rappresentazione grafica.
import it.gioco.settemezzo.view.SchermataRiepilogo;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer; //importo il Timer permettendomi di eseguire un'operazione dopo un certo intervallo di tempo

import java.util.List;

/**
 * Questa classe gesstisce lo svolgimento della partita, coordina le interazioni tra il Model e la View.
 */
public class ControllerPartita {
	
	private final Partita partita; // è il riferimento al modello che gestisce la partita e le sue regole.
	private final PannelloGioco pannelloGioco; // è il riferimento al pannello grafico della partita
	private final ControllerPrincipale controllerPrincipale; // è il riferimento al controller principale dell'applicazione
	private Timer timerCPU; //Timer utilizzato per gestire le pescate della CPU con brevi pause
	private Timer timerCronometro; //Timer utilizzato per aggiornare il cronometro della partita
	private long istanteInizio; //Memorizza l'istante in cui è iniziata la partita
	private final SchermataRiepilogo schermataRiepilogo;
	
	
	
	/**
	 * Costruttore del controller della partita
	 * 
	 * @param nomeGiocatore è il nome scelto dall'utente
	 * @param pannelloGioco è il pannello grafico della partita
	 * @param controllerPrincipale è il controller principale dell'applicazione.
	 */
	public ControllerPartita(String nomeGiocatore, PannelloGioco pannelloGioco, ControllerPrincipale controllerPrincipale, SchermataRiepilogo schermataRiepilogo) {
		
		this.pannelloGioco = pannelloGioco; //vado a memorizzare il riferimento al pannello grafico della partita
		
		this.controllerPrincipale = controllerPrincipale; //vado a memorizzare il riferimento al controller principale
		
		this.schermataRiepilogo = schermataRiepilogo; // memorizzo il riferimento alla schermata di riepilogo
		
		this.partita = new Partita(nomeGiocatore); //vado a creare una nuova partita passando al Model il nome del giocatore umano
		
		this.partita.iniziaPartita(); //Avvio la partita, facendo iniziare la prima mano.
		
		avviaCronometro(); //vvio il cronometro all'inizio della partita
		
		this.pannelloGioco.getPannelloGiocatore().getTabellaNome().setText(nomeGiocatore); // Aggiorno il nome visualizzato nel pannello del giocatore umano.
		
		visualizzaCarteIniziali(); // vado a visualizzare le carte distribuite all'inizio della partita
		
		Carta primaCarta = partita.getGiocatoreUmano().getCarteRicevute().get(0); //vado a verificare se la carta iniziale del giocatore umano è la matta
		
		if(primaCarta.isMatta() == true) {
			gestisciSceltaMatta(); //chiedo al giocatore di scegliere il valore della matta
		} else {
			aggiornaPunteggi(); //vado ad aggiornare i punteggi iniziali dei due partecipanti
		}
		
		registraEventi(); //registro gli eventi dei pulsanti nella partita
		
		//Verfico se la mano iniziale è già conclusa
		if(partita.getManoCorrente().getStato() == StatoMano.CONCLUSA) {
			
			mostraCarteCPU(); //mostro le carte della CPU
			
			mostraRisultatoMano(); //mostro il risultato della mano
			
			//Disabilito entrambi i pulsanti perchè la mano è terminata
			pannelloGioco.getPannelloComandi().getPulsantePesca().setEnabled(false);
			pannelloGioco.getPannelloComandi().getPulsanteStai().setEnabled(false);
			
		} else if (partita.getManoCorrente().isUltimaMano() == true) {
			
			//Nell'ultima mano no è possibile pescare altre carte
			pannelloGioco.getPannelloComandi().getPulsantePesca().setEnabled(false);
		}
		
	}
	
	
	/**
	 * Metodo che avvia il cronometro della partita
	 */
	private void avviaCronometro() {
		
		istanteInizio = System.currentTimeMillis(); //momento essatto in cui inizia la partita
		
		//creo un timer che aggiorna il cronometro ogni secondo
		timerCronometro = new Timer(1000, new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				long tempoTrascorso = (System.currentTimeMillis() - istanteInizio) / 1000; //calcolo il tempo trascorso dall'inio della partita
				
				long minuti = tempoTrascorso / 60; //calcolo i minuti trascorsi
				
				long secondi = tempoTrascorso % 60; //calcolo i secondi trascorsi
				
				String tempoFormattato = String.format("%02d:%02d", minuti, secondi); //Formatto il tempo nel formato minuti:secondi
				
				pannelloGioco.getTempo().setText("Tempo: " + tempoFormattato); //aggiorno il cronometro

			}
		});
		
		//avvio il cronometro
		timerCronometro.start();
	}
	
	
	/**
	 * Metodo che registra gli eventi dei pulsanti presenti nel pannello dei comandi
	 */
	private void registraEventi() {
		
		pannelloGioco.getPannelloComandi().getPulsantePesca().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				pescaCartaGiocatore(); //vado a richiamare il metodo che gestirà la pesca della carta
			}
		});
		
		//collego il pulsante Stai al relativo evento
		pannelloGioco.getPannelloComandi().getPulsanteStai().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				terminaTurnoGiocatore(); //richiamo il metodo che gestirà la conclusioe del turno umano
			}
		});
	}
	
	
	/**
	 * Metodo per visualizzare le carte iniziali distribuite ai due partecipanti.
	 * Le carte del giocatore umano sono mostrate scoperte mentre quelle della CPU sono mostrate coperte.
	 */
	private void visualizzaCarteIniziali() {
		
		pannelloGioco.getPannelloGiocatore().getPannelloCarte().removeAll(); // vado a rimuovere le carte della partita precedente dal pannello del giocatore
		
		pannelloGioco.getPannelloCPU().getPannelloCarte().removeAll(); // vado a rimuovere le carte della partita precedente dal pannello della CPU
		
		pannelloGioco.getPannelloGiocatore().getTabellaPunteggio().setText("Punteggio: 0"); //inizializzo il punteggio del giocatore umano
		
		pannelloGioco.getPannelloCPU().getTabellaPunteggio().setText("Punteggio: --"); //nascondo il punteggio della CPU durante il turno del giocatore
				
		pannelloGioco.getPunteggi().setText(partita.getGiocatoreUmano().getNome() + ": " + partita.getVittorieGiocatore() + " | CPU: " + partita.getVittorieCPU()); //aggiorno la casella superiore con i punteggi iniziali
		
		pannelloGioco.getPannelloInformazioni().getMessaggio().setText("È il tuo turno! PESCA oppure STAI"); //imposto il turno iniziale sul giocatore umano
		
		pannelloGioco.getPannelloComandi().getPulsantePesca().setEnabled(!partita.getManoCorrente().isUltimaMano()); // abilito il pulsante pesca solo se non si tratta dell'ultima mano
		
		pannelloGioco.getPannelloComandi().getPulsanteStai().setEnabled(true); //Riattivo il pulsante per terminare il turno
		
		
		for (Carta carta : partita.getGiocatoreUmano().getCarteRicevute()) { //vado a recuperare le carte ricevute dal giocatore umano
			
			CartaGrafica cartaGrafica = new CartaGrafica(carta); //creo la rappresentazione grafica della carta scoperta
			
			pannelloGioco.getPannelloGiocatore().getPannelloCarte().add(cartaGrafica); //vado ad aggiungere la carta al pannello del giocatore umano.
			
		}
		
		int numeroCarteCPU = partita.getGiocatoreCPU().getCarteRicevute().size(); //vado a recuperare il numero di carte ricevute dalla CPU
		
		for(int i = 0; i < numeroCarteCPU; i++) { //creo una rappresentazione coperta per ogni carta della CPU
			
			CartaGrafica cartaCoperta = new CartaGrafica(); //creo la carta grafica utilizzando il dorso
			
			pannelloGioco.getPannelloCPU().getPannelloCarte().add(cartaCoperta); //aggiungo la carta coperta al pannello della CPU
			
		}
		
		pannelloGioco.revalidate(); //vado ad aggiornare il pannello per rendere visibili le carte aggiunte
		pannelloGioco.repaint(); //"Ridisegno" il pannello con le nuove carte
	}
	
	
	/**
	 * Mostra scoperte tutte le carte attualmente possedute dalla CPU
	 */
	private void mostraCarteCPU() {
		
		JPanel pannelloCarteCPU = pannelloGioco.getPannelloCPU().getPannelloCarte(); //Recupero il contenitore grafico delle carte della CPU
		
		pannelloCarteCPU.removeAll(); //rimuobo le carte coperte visualizzate in precedenza
		
		List<Carta> carteCPU = partita.getGiocatoreCPU().getCarteRicevute(); //vado a recuperare le carte effettivamente possedute dalla CPU
		
		//scorro tutte le carte della CPU.
		for (Carta carta: carteCPU) { 
			
			
			CartaGrafica cartaGrafica = new CartaGrafica(carta); //creo la rappresentazione grafica con il fronte visibile
			
			pannelloCarteCPU.add(cartaGrafica); //aggiungo la carta scoperta al pannello della CPU
			
		}
		
		pannelloGioco.getPunteggi().setText(partita.getGiocatoreUmano().getNome() + ": " + partita.getVittorieGiocatore() + " | CPU: " + partita.getVittorieCPU()); //Aggiorno la casella superiore con entrambi i punteggi
		
		
		pannelloCarteCPU.revalidate(); //aggiorno la disposizione grafica delle carte
		
		pannelloCarteCPU.repaint(); //"ridisegno" il pannello della CPU
		
	}
	
	
	/**
	 * Metodo che gestisce una singola azione della CPU durante il suo turno.
	 */
	private void eseguiAzioneCPU() {
		
		Mano manoCorrente = partita.getManoCorrente(); //recupero la mano attualmente in corso
		
		//verifico che la mano non sia già conclusa
		if (manoCorrente.getStato() == StatoMano.CONCLUSA) {
			mostraRisultatoMano();
			return;
		}
		
		double punteggioUmano = partita.getGiocatoreUmano().calcolaPunteggio();  //recupero il punteggio attuale del giocatore umano
		
		GiocatoreCPU cpu = partita.getGiocatoreCPU(); //recupero il riferimento alla CPU
		
		if(cpu.decidiSePescare(punteggioUmano) == true) { //verifico se la CPU deve pescare un'altra carta
			
			manoCorrente.pescaCarta(cpu); //Chiedo al Model di far pescare una carta alla CPU
			
			mostraCarteCPU(); //visualizzo le carte della CPU scoperte
			
			//verifico se la mano è terminata, ad esmepio per esaurimento del mazzo
			if(manoCorrente.getStato() == StatoMano.CONCLUSA) {
				
				mostraRisultatoMano(); //mostro il risultato della mano appena conclusa
				
				programmaNuovaMano(); //programo l'avvio della mano successiva
				
				return; //vado ad interrompere la gestione dell'azione della CPU
			}
			
			double punteggioCPU = cpu.calcolaPunteggio(); //recupero il punteggio aggiornato della CPU
			
			pannelloGioco.getPannelloCPU().getTabellaPunteggio().setText("Punteggio: " + punteggioCPU); //vado a mostrare il punteggio della CPU durante il suo turno
			
			if(cpu.sballa() == true) { //vado a verificare se la CPU ha superato 7,5
				
				manoCorrente.concludiMano(); //concludo la mano perchè la CPU ha sballato
				
				mostraRisultatoMano(); //Mostro il risultato della mano
				
				programmaNuovaMano(); //programmo l'avvio della mano successiva dopo due secondi
				
				return; //Interrompo la gestione dell'azione della CPU
			}
			
			if(cpu.decidiSePescare(punteggioUmano) == true) { //verifico se la CPU deve continuare a pescare
				
				avviaTurnoCPU(); //avvio un nuovo timer prima della prossima pescata
				
			} else {
				
				manoCorrente.concludiMano(); //La CPU non deve pescare e conclude la mano
				
				mostraRisultatoMano(); //Mostro il risultato della mano
				
				programmaNuovaMano(); //Programmo l'avvio della mano successiva dopo due secondi
			}
		} else {
			
			mostraCarteCPU(); //mostro le carte della CPU scoperte
			
			manoCorrente.concludiMano(); //la CPU decide di non pescare e conclude la mano
			
			mostraRisultatoMano(); //mostro il risultato della mano
			
			programmaNuovaMano(); //programmo l'avvio della mano successiva dopo due secondi
		}
	
	}
	
	
	/**
	 * Metodo che aggiorna i punteggi visualizzati nella schermata della partita
	 */
	private void aggiornaPunteggi() {
		
		double punteggioUmano = partita.getGiocatoreUmano().calcolaPunteggio(); //recupero il punteggio attuale del giocatore umano
		
		pannelloGioco.getPannelloGiocatore().getTabellaPunteggio().setText("Punteggio: " + punteggioUmano);  //vado ad aggiornare il punteggio visualizzato nel pannello del  giocatore
		
		pannelloGioco.getPannelloCPU().getTabellaPunteggio().setText("Punteggio: --");  //vado a nascondere il punteggio della CPU durante il turno umano
		
		pannelloGioco.getPunteggi().setText(partita.getGiocatoreUmano().getNome() + ": " + partita.getVittorieGiocatore() + " | CPU: " + partita.getVittorieCPU()); // aggiorno i punteggi dei giocatori nella finestrella in alto a sinistra
	}
	
	
	/**
	 * Mostra il risultato della mano appena conclusa
	 */
	private void mostraRisultatoMano() {
		
		
		VincitoreMano vincitore = partita.getManoCorrente().getVincitore(); //recupero il vincitore della mano dal Model
		
		// recupero e visualizzo il punteggio finale del giocatore umano
		double punteggioUmano = partita.getGiocatoreUmano().calcolaPunteggio();	
		pannelloGioco.getPannelloGiocatore().getTabellaPunteggio().setText("Punteggio: " + punteggioUmano);
		
		// recupero e visualizzo il punteggio finale della CPU
		double punteggioCPU = partita.getGiocatoreCPU().calcolaPunteggio();	
		pannelloGioco.getPannelloCPU().getTabellaPunteggio().setText("Punteggio: " + punteggioCPU);
		
		//Vado a verificare quale partecipante ha vinto la mano
		if (vincitore == VincitoreMano.GIOCATORE) {
			
			pannelloGioco.getPannelloInformazioni().getMessaggio().setText("Hai vinto la mano!"); //comunico la vittoria del giocatore umanno
			
		} else if (vincitore == VincitoreMano.CPU) {
			
			pannelloGioco.getPannelloInformazioni().getMessaggio().setText("La CPU ha vinto la mano!"); //comunico la vittoria della CPU
			
		}
		
		//Disabilito entrambi i pulsanti perchè la mano è terminata
		pannelloGioco.getPannelloComandi().getPulsantePesca().setEnabled(false);
		pannelloGioco.getPannelloComandi().getPulsanteStai().setEnabled(false);
		
		
	}
	
	
	/**
	 * Chiede al giocatore umano di scegliere il valore da assegnare alla matta
	 * 
	 * @return true se il valore è stato assegnato.
	 */
	private boolean gestisciSceltaMatta() {
		
		String[] valoriDisponibili = { "0.5", "1", "2", "3", "4", "5", "6", "7"}; // vado a definire i valori possibili che il giocatore può assegnare alla matta
		
		String scelta = null;
		
		while (scelta == null) { //continuo a chiedere una scelta finchè il giocatore non seleziona un valore
			
			//mostro la finestra con i valori selezionabili per la matta
			scelta = (String) JOptionPane.showInputDialog(pannelloGioco, "Scegli il valore da assegnare alla matta:", "Valore della matta", JOptionPane.QUESTION_MESSAGE, null, valoriDisponibili, valoriDisponibili[0]);
			
			//Se il giocatore annulla, gli comunico che deve effettuare una scelta
			if (scelta == null) {
				
				JOptionPane.showMessageDialog(pannelloGioco, "Devi scegliere un valore per continuare la partita.", "Scelta obbligatoria", JOptionPane.INFORMATION_MESSAGE);
			}
		}
		
		double valoreScelto = Double.parseDouble(scelta); //vado a convertire la scelta da String a double
		
		partita.getManoCorrente().assegnaValoreMatta(partita.getGiocatoreUmano(), valoreScelto); //comunico al Model il valore scelto dal giocatore.
		
		aggiornaPunteggi(); //aggiorno i punteggi dopo l'assegnazione della matta.
		
		return true; //comunico che la scelta è stata completata.
		
	}
	
	
	/**
	 * Metodo che getisce la pesca di una carta da parte del giocatore umano
	 */
	private void pescaCartaGiocatore() {
		
		
		Mano manoCorrente = partita.getManoCorrente(); //recupero la mano attualmente in corso
		
		List<Carta> cartePrimaDellaPesca = partita.getGiocatoreUmano().getCarteRicevute(); //recupero le carte possedute dal giocatore prima della pesca
		
		int numeroCartePrima = cartePrimaDellaPesca.size(); //vado a memorizzare il numero di carte possedute prima della pesca
		
		manoCorrente.pescaCarta(partita.getGiocatoreUmano()); //vado a chiedere al Model di far pescare una carta al giocatore umano
		
		List<Carta> carteDopoLaPesca = partita.getGiocatoreUmano().getCarteRicevute(); //vado a recuperare le carte possedute dal giocatore dopo la pesca
		
		//Vado a verificare se la pesca ha effettivamente aggiunto una nuova carta
		if (carteDopoLaPesca.size() == numeroCartePrima) {
			
			//vado a verificare se la mano è stata conclusa perchè il mazzo è esaurtito
			if (manoCorrente.getStato() == StatoMano.CONCLUSA) {
				
				mostraRisultatoMano(); //mostro il risultato della mano
				
				//Aggiorno la visualizzazione delle carte e dei pannelli
				pannelloGioco.revalidate();
				pannelloGioco.repaint();
				
				programmaNuovaMano(); //Programmo l'avvio della mano successiva
				
			}
			return; //Interrompo la gestione della pesca perchè non è stata aggiunta alcuna carta
		}
		
		
		
		Carta nuovaCarta = carteDopoLaPesca.get(numeroCartePrima); //recupero la carta appena pescata
		
		CartaGrafica cartaGrafica = new CartaGrafica(nuovaCarta); //creo la rappresentazione grafica della nuova carta scoperta
		
		pannelloGioco.getPannelloGiocatore().getPannelloCarte().add(cartaGrafica); //aggiungo la nuova carta al pannello del giocatore umano
		
		//aggiorno la visualizzazione del pannello
		pannelloGioco.revalidate();
		pannelloGioco.repaint();
		
		
		if(nuovaCarta.isMatta() == true) { //verifico se la carta appena pescata è la matta
			
			boolean mattaValorizzata = gestisciSceltaMatta(); //vado a chiedere al giocatore di scegliere il valore dela matta pescata
			
			if(mattaValorizzata == false) { //nel caso in cui il giocatore annulli la scelta, interrompo la gestione della pesca
				return;
			}
			
		} else {
			
			aggiornaPunteggi(); //aggiorno il punteggio del giocatore umano se la carta non è matta.
		}
		
		if(manoCorrente.getStato() == StatoMano.CONCLUSA) { //vado a verificare se la mano è stata conclusa dopo la pesca
			
			mostraRisultatoMano(); //mostro il risultato della mano appena conclusa
			
			programmaNuovaMano(); //vado a programmare l'avvio della mano successiva dopo due secondi
			
			return; //vado ad interrommpere la gestione della pesca
		}
				
	}
	
	
	/**
	 * Metodo che gestisce la conclusione del turno del giocatore umano
	 */
	private void terminaTurnoGiocatore() {
		
		Mano manoCorrente = partita.getManoCorrente(); //recupero la mano che è attualemnte in corso
		
		if(manoCorrente.getStato() == StatoMano.CONCLUSA) { //verifico che la mano non sia già conclusa
			return;
		}
		
		manoCorrente.concludiTurnoGiocatore(); //vado  acomunicare al Model che il giocatore umano ha terminato il proprio turno
		
		pannelloGioco.getPannelloInformazioni().getMessaggio().setText("È il turno della CPU! LA CPU STA GIOCANDO..."); //aggiorno l'indicazione del turno nella schermata
		
		avviaTurnoCPU(); //avvio il turno della CPU con il timer
	}
	
	
	/**
	 * Metodo che avvia il turno della CPU utilizzando un timer per gestire le pause tra le pescate
	 */
	private void avviaTurnoCPU() {
		
		pannelloGioco.getPannelloInformazioni().getMessaggio().setText("La CPU sta giocando.."); //vado ad impostare il messaggio che informa il giocatore
		
		timerCPU = new Timer(1000, new ActionListener() { //creo un timer con una pausa iniziale di un secondo
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				eseguiAzioneCPU(); //eseguo una singola azione della CPU
			}
		});
		
		timerCPU.setRepeats(false); //il timer deve eseguire una sola volta ogni avvio
		
		timerCPU.start(); //avvio il timer
	}
	
	
	/**
	 * Metodo che gestisce il passaggio allamano successiva oppure la conclusione della partita
	 */
	public void avviaNuovaMano() {
		
		partita.registraRisultatoMano(); // vado a registrare il risultato della mano appena conclusa
		
		
		//continuo a verificare se è possibile avviare una nuova mano
		while (partita.isPartitaTerminata() == false) {
			
			partita.iniziaNuovaMano(); // Avvio la mano successiva
			
			//Verifico se la partita è terminata perchè non ci sono abbastanza carte
			if(partita.isPartitaTerminata() == true) {
				
				break; //interrompo il ciclo e passo al riepilogo finale
				
			}
			
			visualizzaCarteIniziali(); //visualizzo le carte iniziali della nuova mano
			
			//Verifico se la nuova mano è già conclusa
			if (partita.getManoCorrente().getStato() == StatoMano.CONCLUSA) {
			
				mostraCarteCPU(); //mostro le carte della CPU
			
				mostraRisultatoMano(); //mostro il risultato della nuova mano
			
				partita.registraRisultatoMano(); //registro il risultato della mano appena 

			} else {
				
				Carta primaCarta = partita.getGiocatoreUmano().getCarteRicevute().get(0); //vado a recuperare la prima carta ricevuta dal giocatore umano
				
				
				//vado a verificare se la carta iniziale è la matta
				if (primaCarta.isMatta() == true) {
			
					gestisciSceltaMatta(); //chiedo al giocatore di scegliere il valore della matta
			
				} else {
			
					aggiornaPunteggi(); // aggiorno i punteggi dei partecipanti
			
				}
				
				//Verifico se la scelta della matta ha concluso la mano
				if(partita.getManoCorrente().getStato() == StatoMano.CONCLUSA) {
					
					mostraCarteCPU(); //mostro le carte della CPU
					mostraRisultatoMano(); //Mostro il risultato della mano
					partita.registraRisultatoMano(); // Registra il risultato
					
				} else {
				
				
				
				//Riattivo entrambi i pulsanti
				pannelloGioco.getPannelloComandi().getPulsantePesca().setEnabled(!partita.getManoCorrente().isUltimaMano());
				pannelloGioco.getPannelloComandi().getPulsanteStai().setEnabled(true);
				
				//Comunico che è iniziato il turno del giocatore
				pannelloGioco.getPannelloInformazioni().getMessaggio().setText("È il tuo turno! PESCA oppure STAI");
				
				return;
				
				}
			}
		}
		//Se il ciclo termina alllora la partita è terminata e dunque mostro il riepilogo finale della partita
		mostraRiepilogoPartita();
	}
	
	
	/**
	 * Aggiorna e mostra il riepilogo finale della partita
	 */
	public void mostraRiepilogoPartita() {
		
		if (timerCronometro != null) { //vado a fermare il cronometro perchè la partita è terminata
			timerCronometro.stop();
		}
		
		
		long durataTotale = (System.currentTimeMillis() - istanteInizio) / 1000; //calcolo la durata complessiva della partita in secondi
		
		long minuti = durataTotale / 60; //calcolo i minuti trascorsi
		
		long secondi = durataTotale % 60; //calcolo i secondi rimanenti
		
		String durataFormattata = String.format("%02d:%02d", minuti, secondi); //formatto la durata nel formato M:S
		
		schermataRiepilogo.getDurataPartita().setText("Durata partita: " + durataFormattata); //mostro la durata nella schermata di riepilogo
		
		
		RisultatoPartita risultato = partita.determinaVincitorePartita(); //vado a recuperare il risultato complessivo della partita
		
		
		//verifico il risultato e preparo il messaggio da visualizzare e il colore
		if (risultato == RisultatoPartita.GIOCATORE) {
			
			schermataRiepilogo.getRisultato().setText("HAI VINTO!");
			schermataRiepilogo.getRisultato().setForeground(Color.GREEN);
			
		} else if (risultato == RisultatoPartita.CPU){
			
			schermataRiepilogo.getRisultato().setText("HAI PERSO!");
			schermataRiepilogo.getRisultato().setForeground(Color.RED);
			
		} else {
			
			schermataRiepilogo.getRisultato().setText("HAI PAREGGIATO!");
			schermataRiepilogo.getRisultato().setForeground(new Color(255, 165, 0));
			
		}
		
		schermataRiepilogo.getVittorieGiocatore().setText("Vittorie giocatore: " + partita.getVittorieGiocatore());  // vado a mostrare il numero di mani vinte dal giocatore umano
		
		schermataRiepilogo.getVittorieCPU().setText("Vittorie CPU: " + partita.getVittorieCPU());  // vado a mostrare il numero di mani vinte dalla CPU
		
		schermataRiepilogo.getManiGiocate().setText("Mani giocate: " + partita.getManiGiocate()); //mostro il numero totale di mani giocate
		
		controllerPrincipale.mostraRiepilogo(); //chiedo al controller principale di visualizzare la schermata finale
	}
	
	
	/**
	 * è il metodo che programma l'avvio della mano successiva dopo una breve pausa.
	 */
	private void programmaNuovaMano() {
		
		Timer timerNuovaMano = new Timer(2000, new ActionListener() { //creo un timer che attende due secondi prima di avviare la nuova mano
			
			
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				avviaNuovaMano(); // Avvio la mano successiva
				
			}
			
		});
		
		timerNuovaMano.setRepeats(false); //vado ad impedire al timer di ripetersi
		timerNuovaMano.start(); //avvio il timer		
	}
}
