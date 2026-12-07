package it.gioco.settemezzo.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


/**
 * Questa classe gesstisce il mazzo di carte che utilizzo durante la partita
 * Ha il compito di creare le carte, mescolarle e distribuirle ai giocatori.
 */
public class Mazzo {
	
	private final List<Carta> carte; //Contiene tutte le carte ancora disponivili per essere pescate
	
	
	/**
	 * Costruttore mazzo
	 */
	public Mazzo() {
		
		this.carte = new ArrayList<>(); //inizializzo la lista che andrà poi a contenere tute e 40 le carte
	}
	
	
	/**
	 * Creo il mazzo italiano da 40 carte
	 */
	public void creaMazzo() {
		carte.clear(); //vado a svuotare la lista per evitare di duplicare eventuali carte
		for(Seme seme : Seme.values()) { //scorrro tutti i semi disponibili
			for(ValoreCarta valore : ValoreCarta.values()) { //per ogni seme creo una carta per ciascun valore
				Carta carta = new Carta(seme, valore);
				carte.add(carta);
			}
		}
	}
	
	
	/**
	 * Mescolo casualmente tutte le carte del mazzo
	 */
	public void mescola() {
		Collections.shuffle(carte);
	}
	
	
	/**
	 * Estraggo la prima carta, la rimuovo dal mazzo e nello stesso momento la restituisco
	 * @return la carta pescata
	 */
	public Carta pescaCarta() {
		if (carte.isEmpty()) {
			throw new IllegalStateException("Il mazzo è esaurito.");
		}
		
		return carte.remove(0);
	}
	
	
	/**
	 * Restituisco il numero di carte ancora disponibili nel mazzo.
	 * @return il numero di carte rimanenti
	 */
	public int getNumeroCarteRimanenti() {
		return carte.size();
	}
}
