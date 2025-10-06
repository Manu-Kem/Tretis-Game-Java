/**
 * 
 */
package fr.eseo.e3.poo.projet.blox.controleur;

import static org.junit.jupiter.api.Assertions.*;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import org.junit.jupiter.api.Test;

import fr.eseo.e3.poo.projet.blox.modele.Puits;
import fr.eseo.e3.poo.projet.blox.modele.UsineDePiece;
import fr.eseo.e3.poo.projet.blox.vue.VuePuits;

/**
 * @author	branly_djime
 * @since	15/04/2023
 *
 */
class GraviteTest {


	public GraviteTest() {
		testTimer();
	}
 
	private void testTimer() { 

		JFrame jf = new JFrame("Test Timer"); 
		Puits puits = new Puits(15, 20);
		VuePuits vuePuits = new VuePuits(puits);

		UsineDePiece.setMode(1);
		puits.setPieceSuivante(UsineDePiece.genererPiece());
		puits.setPieceSuivante(UsineDePiece.genererPiece());
		
		Gravite gravite = new Gravite(vuePuits);
	
		jf.add(vuePuits);
		jf.setVisible(true); 
		jf.setSize(vuePuits.getPreferredSize()); 
		jf.setLocationRelativeTo(null);
		jf.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
		jf.pack();
	}
	
	
	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable () {
			@Override
			public void run() {
				new GraviteTest();
			}
		});
	}

}
