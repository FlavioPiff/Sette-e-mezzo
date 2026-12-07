package it.gioco.settemezzo.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import lombok.Getter;

/**
 * Questa classe rappresenta un giocatore generico (astratto)
 * contiene le funzionalità comuni sia al giocatore umano che alla CPU
 */
@Getter
public abstract class Giocatore {
	

	private final String nome; //nome identificativo del giocatore
	private final List<Carta> carteRicevute; //lista delle carte che il giocatore ha ricevuto durante la mano
	private Double valoreMatta; //memorizza il valore scelto per la matta, nel caso in cui il giocatore ne possegga una
	
	
	/**
	 * Costruttore che verrà utilizzatto dalle classi GiocatoreUmano e GiocatoreCPU
	 * 
	 * @param nome rappresenta il nome del giocatore.
	 */
	protected Giocatore(String nome) {
		this.nome = Objects.requireNonNull(nome);
		this.carteRicevute = new ArrayList<>();
		this.valoreMatta = null;
	}
	
	
	/**
	 * Metodo Get che restituisce una copia non modificabile delle carte del giocatore
	 * ho scelto di fare ciò perchè lombok genera già getter degli attributi in automatico
	 * ma per carteRicevute utilizzo un getter personalizzato che impedisce alle altre
	 * classi di modificare direttamente la lista, proteggendo i dati del giocatore
	 * 
	 * @return lista non modificabile delle carte ricevute dal giocatore durante la mano
	 */
	public List<Carta> getCarteRicevute(){
		return Collections.unmodifiableList(carteRicevute);
	}
	
	
	/**
	 * Metodo che aggiunge una carta alla lista delle carte ricevute dal giocatore
	 * @param carta è la carta da aggiungere alla lista ("la mano del giocatore")
	 */
	public void riceviCarta(Carta carta) {
		carteRicevute.add(Objects.requireNonNull(carta));
	}
	
	
	/**
	 * Calcola il punteggio totale delle carte in mano al giocatore
	 * @return il punteggio complessivo della manoo del giocatore
	 */
	public double calcolaPunteggio() {
		double punteggio = 0;
		for(Carta carta : carteRicevute) {
			if (!carta.isMatta()) { //nel caso in cui la carta non è una matta andiamo ad utilizzare il suo valore nominale
				punteggio = punteggio + carta.getValore().getValore();
			} else {
				
				 if (valoreMatta == null) { //se è presenta la matta controllo che abbia già un valore assegnato
					 throw new IllegalStateException("La matta non ha ancora un valore associato.");
				 }
				punteggio = punteggio + valoreMatta;
			}
		}
		return punteggio;
	}
	
	
	/**
	 * Calcola il punteggio delle carte del giocatore escludendo la matta.
	 * 
	 * Si tratta di un metodo utile per determinare quale valore può essere
	 * assegnato alla matta senza superare il punteggio massimo di 7,5
	 * 
	 * @return il punteggio totale delle carte diverse dalla matta nelle mani del giocatore.
	 */
	public double calcolaPunteggioSenzaMatta() {
		double punteggio = 0; //inizializzo il valore della somma delle carte nella mano del giocatore a zero.
		
		for (Carta carta : carteRicevute) { //scorro tutte le carte ricevute dal giocatore
			if(carta.isMatta() == false) { //vado a considerare solamente le carte che non sono la matta
				punteggio = punteggio + carta.getValore().getValore(); //aggiungo al valore della somma delle carte nella mano il valore nominale della carta
			}
		}
		
		return punteggio; //restituisco la somma dei valori delle carte considerate
	}
	
	
	/**
	 * Controllo che il punteggio delle carte in mano al giocatore non superi 7,5 (che non abbia sballato)
	 * @return true nel caso in cui abbia sballato, altrimenti restituisce false
	 */
	public boolean sballa() {
		return calcolaPunteggio() > 7.5;
	}
	
	
	/**
	 * Metodo che azzera le carte e il valore della matta prima di iniziare una nuova mano.
	 */
	public void azzeraMano() {
		carteRicevute.clear();
		valoreMatta = null;
	}
	
	
	/**
	 * Assegno il valore scelto alla matta
	 * @param valore che il giocatore decide di voeler assegnare alla matta
	 */
	public void impostaValoreMatta(double valore) {
		if(valoreMatta != null) {
			throw new IllegalStateException("Il valore della matta è già stato assegnato.");
		}
		if(valore == 0.5 || valore == 1 || valore == 2 || valore == 3 || valore == 4 || valore == 5 || valore == 6 || valore == 7) {
			valoreMatta = valore; //setto il valore della matta con quello scelto dal giocatore
		} else {
			throw new IllegalArgumentException("Valore per la matta non consentito"); //mostro un messaggio di errore se il giocatore ha passato un valore nel parametro non valido
		}
	}

}
