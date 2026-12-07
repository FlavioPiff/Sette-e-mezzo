package it.gioco.settemezzo.model;

import lombok.Getter;


/**
 * Questo enum contiene tutti i valori delle carte del mazzo napoletano
 * e il rispettivo punteggio che utilizziamo nel gioco.
 */
@Getter
public enum ValoreCarta {
	
	ASSO(1.0),
	DUE(2.0),
	TRE(3.0),
	QUATTRO(4.0),
	CINQUE(5.0),
	SEI(6.0),
	SETTE(7.0),
	FANTE(0.5),
	CAVALLO(0.5),
	RE(0.5);
	
	
	private final double valore; // Memorizza il punteggio associato a ciascun valore della carta.
	
	private ValoreCarta(double valore) { //costruttore che viene utilizzato per assegnare il punteggio ad ogni elemento dell'enum
		this.valore = valore;
	}
	
}
