package it.gioco.settemezzo.model;


/**
 * Quest'enumerazione rappresenta i ppossibili risultati complessivi della partita
 */
public enum RisultatoPartita {
	GIOCATORE, //la partita è stata vinta dall'utente
	CPU, //la partita è stata vinta dalla CPU
	PAREGGIO // i due partecipanti hanno vinto lo stesso numero di mani
}
