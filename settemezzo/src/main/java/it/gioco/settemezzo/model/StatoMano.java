package it.gioco.settemezzo.model;


/**
 * Enum che rappresenta i possibili stati di una mano di gioco
 * Ci permette di sapere in quale fase del gioco ci troviamo
 */
public enum StatoMano {
	
	NON_INIZIATA, //mano non ancora iniziata
	TURNO_GIOCATORE, //l'utente deve decidere se pescare o fermarsi
	TURNO_CPU, //la CPU sta giocando il suo turno
	CONCLUSA //la mano è terminata e il risulatato è stato determinato
}
