package it.gioco.settemezzo.model;

import java.util.Objects;

import lombok.Getter;


/**
 * Questa classe rappresenta una singola carta del mazzo di carte napoletane.
 * Ogni carta è caratterizzata da un seme e da un valore.
 */
@Getter
public class Carta {
	
	private final Seme seme; // indica il seme della carta
	private final ValoreCarta valore; //indica il valore della carta
	
	
	/**
	 * Costruisce una nuova carta con il seme e il valore specificati
	 * 
	 * @param seme è il seme della carta
	 * @param valore è il valore della carta
	 */
	public Carta(Seme seme, ValoreCarta valore) { 
		
		this.seme = Objects.requireNonNull(seme); //controllo che il seme ricevutionon siano null
		this.valore = Objects.requireNonNull(valore); //stesso controllo della riga sopra ma con il valore
	}
	
	
	/**
	 * Controlla se la carta è la matta (RE di Denari).
	 * 
	 * @return true se la carta è il RE di Denari, altrimenti restituisce false.
	 */
	public boolean isMatta() {	
		return seme == Seme.DENARI && valore == ValoreCarta.RE;
	}
	
}
