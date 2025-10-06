package fr.eseo.e3.poo.projet.blox.vue;

import java.awt.Color;
import java.awt.Graphics2D;
import fr.eseo.e3.poo.projet.blox.modele.Tas;

/**
 * @author	branly_djime
 * @since	13/04/23
 */

public class VueTas {
	
	public static final double MULTIPLIER_NUANCE = 0.7; 
	private static  Tas tas;
	private VuePuits vuePuits;
	
	public VueTas(VuePuits vuePuits) {
		this.vuePuits = vuePuits;
		tas = new Tas(vuePuits.getPuits());
		//tas = new Tas(vuePuits.getPuits(), 15);
	}
	
	public Color nuance(Color couleur) {
		int r = couleur.getRed();  
		int g = couleur.getGreen();
		int b = couleur.getBlue();
		r += (int)(255-r)*MULTIPLIER_NUANCE;
		g += (int)(255-g)*MULTIPLIER_NUANCE;
		b += (int)(255-b)*MULTIPLIER_NUANCE;
		return new Color(r,g,b);
	}
	 
	public void afficher(Graphics2D g2D) {
		int lines = tas.getElements().length;
		int columns = tas.getElements()[0].length;
		for(int i=0; i<lines; i++) {
			for(int j=0; j<columns; j++) {
				if(tas.getElements()[i][j]!=null) {
					int x = tas.getElements()[i][j].getCoordonnees().getAbscisse()*this.getVuePuits().getTaille();
					int y = tas.getElements()[i][j].getCoordonnees().getOrdonnee()*this.getVuePuits().getTaille();
					g2D.setColor(nuance(tas.getElements()[i][j].getCouleur().getCouleurPourAffichage()));
					g2D.fill3DRect(x, y, this.getVuePuits().getTaille(), this.getVuePuits().getTaille(), true);
				}
			}
		}
	}
	public Tas getTas() {
		return tas;
	}
	public static void setTas(Tas tas) {
		VueTas.tas = tas;
	}
	public VuePuits getVuePuits() {
		return this.vuePuits;
	}
}
