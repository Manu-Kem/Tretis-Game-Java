package fr.eseo.e3.poo.projet.blox.controleur;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import fr.eseo.e3.poo.projet.blox.modele.Puits;
import fr.eseo.e3.poo.projet.blox.modele.UsineDePiece;
import fr.eseo.e3.poo.projet.blox.vue.VuePuits;

/**
 * @author	djime_branly
 * @since	21/03/2023
 */
public class PieceRotationTest {
	public PieceRotationTest() {
		testSensHoraire();
		testSensAntiHoraire(); 
	}
 
	private void testSensHoraire() { 

		JFrame jf = new JFrame("Puits et Click Droit"); 
		Puits puits = new Puits(7,15);
		UsineDePiece.setMode(2);
		VuePuits vuePuits = new VuePuits(puits);
		puits.setPieceSuivante(UsineDePiece.genererPiece());
		puits.setPieceSuivante(UsineDePiece.genererPiece());
		jf.add(vuePuits);
		jf.setVisible(true); 
		jf.setSize(vuePuits.getPreferredSize()); 
		jf.setLocationRelativeTo(null);
		jf.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
		jf.pack(); 
	}
	
	
	private void testSensAntiHoraire() { 

		JFrame jf = new JFrame("Puits et Click gauche"); 
		Puits puits = new Puits(7, 15);
		UsineDePiece.setMode(2);
		VuePuits vuePuits = new VuePuits(puits);
		puits.setPieceSuivante(UsineDePiece.genererPiece());
		puits.setPieceSuivante(UsineDePiece.genererPiece());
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
				new PieceRotationTest();
			}
		});
	}
}
