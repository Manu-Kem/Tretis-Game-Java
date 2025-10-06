/**
 * 
 */
package fr.eseo.e3.poo.projet.blox.vue;
import javax.swing.SwingUtilities;

import fr.eseo.e3.poo.projet.blox.modele.Puits;
import fr.eseo.e3.poo.projet.blox.modele.UsineDePiece;

import javax.swing.JFrame;

/**
 * @author branly_djime
 * @since 31/03/2023 
 * 
 */
public class VuePuitsAffichageTest { 
 
	public VuePuitsAffichageTest() {
		 testConstructeurPuits();
		 testConstructeurPuitsTaille();
	}

	private void testConstructeurPuits() {
		JFrame jf = new JFrame("Puits"); 
		Puits puits = new Puits(); 
		VuePuits vuePuits = new VuePuits(puits);
		UsineDePiece.setMode(2);
		puits.setPieceSuivante(UsineDePiece.genererPiece());
		puits.setPieceSuivante(UsineDePiece.genererPiece());
		vuePuits.setPuits(vuePuits.getPuits());
		vuePuits.setTaille(vuePuits.getTaille());
		jf.add(vuePuits);
		jf.setVisible(true);
		jf.setSize(vuePuits.getPreferredSize());
		jf.setLocationRelativeTo(null);
		jf.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
		jf.pack();
	}
	
	private void testConstructeurPuitsTaille() {
		JFrame jf = new JFrame("Puits et taille");
		VuePuits vuePuits = new VuePuits(new Puits(), 20);
		UsineDePiece.setMode(2);
		vuePuits.getPuits().setPieceSuivante(UsineDePiece.genererPiece());
		vuePuits.getPuits().setPieceSuivante(UsineDePiece.genererPiece());
		jf.add(vuePuits);
		jf.setVisible(true);
		jf.setSize(vuePuits.getPreferredSize());
		jf.setLocationRelativeTo(null);
		jf.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE) ;
		jf.pack();
	}
	
	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable () {
			@Override
			public void run() {
				new VuePuitsAffichageTest ();
			}
		});
	}

}
