package it.gioco.settemezzo.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import it.gioco.settemezzo.view.SchermataRiepilogo;


public class ControllerRiepilogo {

	private final SchermataRiepilogo schermataRiepilogo; // riferimento alla schermata riepilogativa gestita dal controller dalla quale recupero i pulsanti

	private final ControllerPrincipale controllerPrincipale; // controller principale che coordina il cambio delle schermate
	
	
	/**
	 * 
	 * Costruttore del controller del riepilogo
	 * 
	 * @param schermataRiepilogo è la schermata riepilogativa da gestire
	 * @param controllerPrincipale è il controller che coordina le schermate
	 */
	public ControllerRiepilogo(SchermataRiepilogo schermataRiepilogo, ControllerPrincipale controllerPrincipale) {
		
		
		this.schermataRiepilogo = schermataRiepilogo;
		this.controllerPrincipale = controllerPrincipale;
		
		registraEventi();
		
	}
	
	
	/**
	 * Metodo che registra gli eventi associati ai pulsanti della schermata riepilogativa.
	 */
	private void registraEventi() {
		
		schermataRiepilogo.getPulsanteMenu().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				controllerPrincipale.mostraMenu(); //torno alla schermata iniziale
				
			}
			
		});
		
		//registro l'evento del pulsante per uscire dal gioco
		schermataRiepilogo.getPulsanteEsci().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				int scelta = JOptionPane.showConfirmDialog(schermataRiepilogo, "Sei sicuro di voler uscire dal gioco?", "Conferma uscita", JOptionPane.YES_NO_OPTION);
				
				if (scelta == JOptionPane.YES_OPTION) {
					System.exit(0); //chiudo il programma
				}
				
			}
			
		});	
	}

}
