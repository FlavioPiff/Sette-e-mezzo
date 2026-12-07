package it.gioco.settemezzo.model;


/**
 * Classe che rappresenta il banco (CPU)
 */
public class GiocatoreCPU extends Giocatore{
	
	private static final double[] VALORI_MATTA = {7, 6, 5, 4, 3, 2, 1, 0.5}; // array di numeri double che rappresentano i valori ammessi che la CPU può assegnare alla matta
	
	
	/**
	 * Costruttore che crea il fiocatore CPU assegnadnogli il nome "CPU"
	 */
	public GiocatoreCPU() {
		super("CPU"); //richiamo il costruttore della superclasse Giocatore.
	}
	
	
	/**
	 * Metodo che va a decidere se la CPU debba o meno pescare un'altra carta
	 * @param punteggioGiocatore è il punteggio attuale del giocatore umano.
	 * @return true se la CPU deve pescare un'altra carta, false se deve fermarsi
	 */
	public boolean decidiSePescare(double punteggioGiocatore) {
		return calcolaPunteggio() < punteggioGiocatore;
	}
	
	
	/**
	 * Con questo metodo la CPU va a scegliere ed assegnare il valore più alto possibile alla matta,
	 * senza però superare il punteggio massimo di 7,5
	 * 
	 */
	public void scegliValoreMatta() {
		
		double punteggioAttuale = calcolaPunteggioSenzaMatta(); //andiamo a calcolare il punteggio delle carte senza considerare la matta
					
		for (double valore : VALORI_MATTA) { //provo i valori ammessi partendo dal più alto
			
			if (punteggioAttuale + valore <= 7.5) { //vado a controllare che il valore scelto permetta di non superare 7,5
				impostaValoreMatta(valore); //andiamo ad assegnare alla matta il valore individuato.
				return; //interrompo l'esecuzione del metodo e lo faccio terminare immediatamente appena il valore è stato assegnato
			}
		}
	}	
}
