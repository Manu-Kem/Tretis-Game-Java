/**
 * 
 */
package fr.eseo.e3.poo.projet.blox.modele.pieces;
import fr.eseo.e3.poo.projet.blox.modele.Element;
import fr.eseo.e3.poo.projet.blox.modele.Puits;
import fr.eseo.e3.poo.projet.blox.modele.BloxException;
//import fr.eseo.e3.poo.projet.blox.modele.BloxException;
import fr.eseo.e3.poo.projet.blox.modele.Coordonnees;
import fr.eseo.e3.poo.projet.blox.modele.Couleur;
import java.awt.Color;

/**
 * @author	branly_djime
 * @since	24/03/2023
 */

public class ZPiece extends Piece{
	
	//@Override
	public ZPiece(Coordonnees coordonnees, Couleur couleur) {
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
		super.getElements().add(new Element(coordonnees.getAbscisse()-1,
				coordonnees.getOrdonnee()-1, couleur));
		
	}
	public void setPosition(int abscisse, int ordonnee) {
		super.setPosition(abscisse, ordonnee);
	}
	
	public void setPuits(Puits puits) {
		super.setPuits(puits);
	}

	public Puits getPuits() {
		return super.getPuits(); 
	}
	
	//@Override
	public String toString() {
		String toString = "ZPiece :\n" + super.toString();
		return toString;
	}
	
	public Color getCouleur() {
		return super.getCouleur();	
	}
	
	public void tourner(boolean sensHoraire) {
	
		try {
			super.tourner(sensHoraire);
		} catch (BloxException e) {
			// TODO Auto-generated catch block
			System.err.println(e);
		}
	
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
