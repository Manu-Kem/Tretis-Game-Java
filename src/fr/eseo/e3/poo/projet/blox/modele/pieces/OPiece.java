
/**
 * 
 */
package fr.eseo.e3.poo.projet.blox.modele.pieces;
import fr.eseo.e3.poo.projet.blox.modele.BloxException;
//import fr.eseo.e3.poo.projet.blox.modele.BloxException;
import fr.eseo.e3.poo.projet.blox.modele.Coordonnees;
import fr.eseo.e3.poo.projet.blox.modele.Couleur;
import fr.eseo.e3.poo.projet.blox.modele.Element;
import fr.eseo.e3.poo.projet.blox.modele.Puits;
import java.util.List;
import java.awt.Color;

/**
 * @author	branly_djime
 * @since	24/03/23
 */

public class OPiece extends Piece {

	//@Override
	public OPiece(Coordonnees coordonnees, Couleur couleur) {
		super(coordonnees, couleur);
	}
	
	//@Override
	protected void setElements(Coordonnees coordonnees, Couleur couleur) {
		super.getElements().clear();
		super.getElements().add(new Element(coordonnees, couleur));
		super.getElements().add(new Element(coordonnees.getAbscisse()+1,
				coordonnees.getOrdonnee(), couleur));
		super.getElements().add(new Element(coordonnees.getAbscisse(),
				coordonnees.getOrdonnee()-1, couleur));
		super.getElements().add(new Element(coordonnees.getAbscisse()+1,
				coordonnees.getOrdonnee()-1, couleur));
	}
	//@Override
	public List<Element> getElements() { 
		return super.getElements();
	}
	
	public void setPuits(Puits puits) {
		super.setPuits(puits);
	}

	public Puits getPuits() {
		return super.getPuits();
	}
	
	//@Override
	public String toString() {
		String toString = "OPiece :\n" + super.toString();
		return toString;
	}

	public Color getCouleur() {
		return super.getCouleur();	
	}
	
	public void tourner(boolean sensHoraire) {
		//super.tourner(sensHoraire);
	}
	
	public void deplacerDe(int deltaX, int deltaY) {
		try {
			super.deplacerDe(deltaX, deltaY);
		} catch (BloxException e) {
			// TODO Auto-generated catch block
			System.err.println(e);
		}
	}
}
