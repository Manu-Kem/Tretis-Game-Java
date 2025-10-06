import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import fr.eseo.e3.poo.projet.blox.modele.Puits;
import fr.eseo.e3.poo.projet.blox.modele.Tas;
import fr.eseo.e3.poo.projet.blox.modele.UsineDePiece;
import fr.eseo.e3.poo.projet.blox.vue.PanneauInformation;
import fr.eseo.e3.poo.projet.blox.vue.VuePuits;
import fr.eseo.e3.poo.projet.blox.vue.VueTas;
import fr.eseo.e3.poo.projet.blox.controleur.Gravite;

public class FallingBloxVersion1 {
	public static Puits puits = new Puits(15, 20);
	public FallingBloxVersion1() {
		JFrame jf = new JFrame();
		jf.setTitle("FallingBlox");
		jf.setLayout(new BorderLayout());
		VuePuits vuePuits = new VuePuits(puits, 30);
		Gravite gravite = new Gravite(vuePuits);
		gravite.setPeridiocite(300);
		PanneauInformation panneauInformation = new PanneauInformation(puits);
		UsineDePiece.setMode(0); 
		puits.setPieceSuivante(UsineDePiece.genererPiece());
		puits.setPieceSuivante(UsineDePiece.genererPiece());
		
		jf.add(vuePuits, BorderLayout.CENTER);
		jf.add(panneauInformation, BorderLayout.EAST);
		
		jf.setVisible(true); 
		jf.setSize(vuePuits.getPreferredSize()); 
		jf.setLocationRelativeTo(null);
		jf.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
		jf.pack();
	}
	
	public static void switchN(String[] table) {
		switch(table.length){ 
			case 1 :	VueTas.setTas(new Tas(puits, Integer.parseInt(table[0])));
						puits.setTas(new Tas(puits, Integer.parseInt(table[0])));
						System.out.println(Integer.parseInt(table[0]));
						break;
			case 2 :	puits.setTas(new Tas(puits, Integer.parseInt(table[0]), Integer.parseInt(table[1])));
						System.out.println(Integer.parseInt(table[0]) + " - " + Integer.parseInt(table[1]));
						break;
			default : 
				puits.setTas(new Tas(puits));
				break;
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable () {
			@Override
			public void run() {
				switchN(args);
				new FallingBloxVersion1();
			}
		});
	}

}
