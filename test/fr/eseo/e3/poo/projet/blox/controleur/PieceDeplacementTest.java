/**
 * 
 */
package fr.eseo.e3.poo.projet.blox.controleur;


import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import fr.eseo.e3.poo.projet.blox.vue.PanneauInformation;
import fr.eseo.e3.poo.projet.blox.modele.Puits;
import fr.eseo.e3.poo.projet.blox.modele.UsineDePiece;
import fr.eseo.e3.poo.projet.blox.vue.VuePuits;

/**
 * @author	branly_djime
 * @@since	03/04/2023
 *
 */
public class PieceDeplacementTest {

	public PieceDeplacementTest() {
		testDeplacementHorizontale();
	}
 
	private void testDeplacementHorizontale() { 

		JFrame jf = new JFrame("Puits et Déplacement horizontale"); 
		 jf.setLayout(new BorderLayout());
		Puits puits = new Puits(15, 20);
		VuePuits vuePuits = new VuePuits(puits, 30);
		PanneauInformation panneauInformation = new PanneauInformation(puits);
		UsineDePiece.setMode(1);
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
				new PieceDeplacementTest();
			}
		});
	}

}
