package it.gioco.settemezzo.view;

import java.awt.Image;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

import it.gioco.settemezzo.model.Carta;


/**
 * questa classe rappresenta graficamente una carta da gioco del mazzo napoletano
 * Permette di visualizzare il fronte oppure il dorso
 * utilizzando le immagini presenti nella cartella resources/carte
 */
public class CartaGrafica extends JLabel {

    private static final long serialVersionUID = 1L; // identificativo necessario per la serializzazione del pannello Swing

    private static final int LARGHEZZA = 100; // larghezza standard che voglio dare alle immagini delle carte.
    private static final int ALTEZZA = 150; // altezza standard che voglio dare alle immagini delle carte
    private static final String PERCORSO_CARTELLA = "/carte/"; // Contiene il percorso della cartella in cui sono salvate le immagini.

    
    /**
     * Costruttore che crea la rappresentazione grafica
     * della carta ricevuta dal Model.
     *
     * @param carta da visualizzare
     */
    public CartaGrafica(Carta carta) {

        if (carta == null) { // controllo che la carta ricevuta non sia null.
            throw new IllegalArgumentException("La carta non può essere null.");
        }

        String nomeFile = determinaNomeFile(carta); // vado a recuperare il nome del file corrispondente alla carta.

        mostraImmagine(nomeFile); // carico e visualizzo l'immagine del fronte della carta
    }

    
    /**
     * Costruttore che crea una carta coperta (dorso)
     * 
     */
    public CartaGrafica() {

        mostraImmagine("dorso.jpg"); // vado a visualizzare il dorso della carta
    }

    
    /**
     * Determina il nome del file .jpg in base al valore e al seme
     * della carta ricevuta.
     *
     * @param carta rappresenta la carta di cui individuare l'immagine
     * @return nome del file .jpg corrispondente alla carta
     */
    private String determinaNomeFile(Carta carta) {

        String nomeValore = carta.getValore().name().toLowerCase(); //recupero il nome del valore della carta e lo rendo minuscolo
        
        String nomeSeme = carta.getSeme().name().toLowerCase(); //recupero il nome del seme della carta e lo rendo minuscolo

        return nomeValore + "_" + nomeSeme + ".jpg"; // vado ad unire il valore e il seme per ottenere il nome del file
    }

    
    /**
     * Questo metodo carica l'immagine indicata, la ridimensiona
     * e la imposta come icona del pannello.
     *
     * @param nomeFile è il nome dell'immagine da caricare
     */
    private void mostraImmagine(String nomeFile) {

        URL percorsoImmagine = getClass().getResource(PERCORSO_CARTELLA + nomeFile); // vado a recuperare il percorso dell'immagine nella cartella resources/carte

        if (percorsoImmagine == null) { // vado a controllare che il file esista nelle risorse.
            throw new IllegalArgumentException("Immagine non trovata: " + nomeFile);
        }

        ImageIcon immagineOriginale = new ImageIcon(percorsoImmagine); // carico l'immagine dal percorso individuato

        Image immagineRidimensionata = immagineOriginale.getImage().getScaledInstance(LARGHEZZA, ALTEZZA, Image.SCALE_SMOOTH); // vado a ridimensionare l'immagine con le dimensioni standard che ho deciso

        setIcon(new ImageIcon(immagineRidimensionata)); // imposot l'immagine ridimensionata come icona dell'etichetta
    }
}
