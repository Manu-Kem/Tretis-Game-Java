/**
 * 
 */
package fr.eseo.e3.poo.projet.blox.controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

import fr.eseo.e3.poo.projet.blox.modele.Puits;
import fr.eseo.e3.poo.projet.blox.vue.VuePuits;

/**
 * @author	branly_djime
 * @since	14/04/2023
 */
public class Gravite implements ActionListener{
	
	private Timer timer;
	private final Puits puits;
	public final VuePuits vuePuits;
	private int periodicite;
	public Gravite(VuePuits vuePuits) {
		this.vuePuits = vuePuits;
		this.puits = vuePuits.getPuits();
		this.periodicite = 300; 
		timer = new Timer(this.periodicite, this);
	}
	 
	public int getPeriodicite() { 
		return this.periodicite;
	}
	
	public void setPeridiocite(int periodicite) {
		this.periodicite = periodicite;
		timer.start();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		this.puits.gravite();
	}
	
}
