/**
 * 
 */
package fr.eseo.e3.poo.projet.blox.modele.pieces;
import fr.eseo.e3.poo.projet.blox.modele.BloxException;
import fr.eseo.e3.poo.projet.blox.modele.Coordonnees;
import fr.eseo.e3.poo.projet.blox.modele.Couleur;
import fr.eseo.e3.poo.projet.blox.modele.Element;
import fr.eseo.e3.poo.projet.blox.modele.Puits;
import fr.eseo.e3.poo.projet.blox.modele.Tas;

import java.awt.Color;

import java.util.List;
import java.util.ArrayList;

/**
 * @author	branly_djime
 * @since	24/03/23
 */ 

public abstract class Piece{
	private List<Element> elements;
	protected Coordonnees coordonnees;
	protected Couleur couleur;
	private Puits puits; 
	
	public Piece(Coordonnees coordonnees, Couleur couleur) {
		this.coordonnees = coordonnees;
		this.couleur = couleur;
		this.elements = new ArrayList<Element>();
		this.setElements(coordonnees, couleur);
		//this.puits = new Puits();
	} 
	
	protected abstract void setElements(Coordonnees coordonnees, Couleur couleur);
	
	public List<Element> getElements(){
		return this.elements;
	}
	
    public void setPuits(Puits puits ) {
        this.puits = puits;
    }
    public Puits getPuits() {
    	return this.puits;
    }
	
    public Color getCouleur() {
    	return this.couleur.getCouleurPourAffichage();
    }
	public void setPosition(int abcisse, int ordonnee) {
		this.setElements(new Coordonnees(abcisse, ordonnee), this.couleur);
	}
	
	public void deplacerDe(int deltaX, int deltaY) throws BloxException{
		if((deltaY<0) || (Math.abs(deltaY) >1 || deltaY>1))  {
			throw new IllegalArgumentException("No such movement");
		}
		if(this.getPuits()!=null) {
			// Out of grid
			boolean outPuits = false;
			for(Element element : this.getElements()) {
				int x = element.getCoordonnees().getAbscisse()+deltaX;
				int y = element.getCoordonnees().getOrdonnee()+deltaY;
				if(x<0 || x>=this.getPuits().getLargeur()){
					outPuits = true;
				}else if(y>=this.getPuits().getProfondeur()) {
					outPuits = true;
				}
				if(outPuits){
					throw new BloxException("Out of Puits boundaries", BloxException.BLOX_SORTIE_PUITS);
				}
			}
			
			boolean collision = false;
			for(Element element : this.getElements()) {
				int x1 = element.getCoordonnees().getAbscisse()+deltaX;
				int y1 = element.getCoordonnees().getOrdonnee()+deltaY;
				if(y1>=0 && this.getPuits().getTas().getElements()[y1][x1]!=null) {
					collision=true;
				}
				if(collision){
					throw new BloxException("Out of Puits boundaries", BloxException.BLOX_SORTIE_PUITS);
				}
			}
		}
		/*
		for(Element element : this.getElements()) {
			int x = element.getCoordonnees().getAbscisse()+deltaX;
			int y = element.getCoordonnees().getOrdonnee()+deltaY;
			// Out of grid
			if(this.getPuits()!=null) {
				if(x<0 || x>=this.getPuits().getLargeur()){
					throw new BloxException("Out of Puits boundaries", BloxException.BLOX_SORTIE_PUITS);
				} else if(y>=this.getPuits().getProfondeur()) {
					throw new BloxException("Collision with bottom boundaries", BloxException.BLOX_COLLISION);
				} else if(y>=0 && this.getPuits().getTas().getElements()[y][x]!=null) {
					// Colliding with element of Tas 
					throw new BloxException("Collision with element(s) of Tas", BloxException.BLOX_COLLISION);
				}
			}
		}
		*/
		// Move the block of deltaX and deltaY
		for(Element element : this.getElements()) {
			element.deplacerDe(deltaX, deltaY);
		}
	}
	 
	public void tourner(boolean sensHoraire) throws BloxException {
		///Sense of the rotation
		int sens = sensHoraire?1:-1;
		//Keep the original coordinates
		int x0 = this.getElements().get(0).getCoordonnees().getAbscisse();
		int y0 = this.getElements().get(0).getCoordonnees().getOrdonnee();
		// Out of grid 
		for(Element element : this.getElements()) {
			int y =  sens*(element.getCoordonnees().getAbscisse()-x0) + y0;
			int x = -sens*(element.getCoordonnees().getOrdonnee()-y0) + x0;
			// Colliding with element of Tas
			if(this.getPuits()!=null) {
				if(x<0 || x>=this.getPuits().getLargeur()){  
					throw new BloxException("Out of Puits boundaries", BloxException.BLOX_SORTIE_PUITS);
				}else if(y>=this.getPuits().getProfondeur()) {
					throw new BloxException("Collision with bottom boundaries", BloxException.BLOX_COLLISION);
				}else if(y>0 && this.getPuits().getTas().getElements()[y][x]!=null) {
					// Colliding with element of Tas 
					throw new BloxException("Collision with element(s) of Tas", BloxException.BLOX_COLLISION);
				}
			}
		}
		
		//Take Block to coordinates (0,0)
		for(Element element : this.getElements()) {
			element.deplacerDe(-x0, -y0);
		}
		
		//Rotate each element of the block
		for(Element element : this.getElements()) {
			int x = element.getCoordonnees().getAbscisse();
			int y = element.getCoordonnees().getOrdonnee();
			element.getCoordonnees().setAbscisse(sens*(-y));
			element.getCoordonnees().setOrdonnee(sens*(x));
		}
				
		//Take Block to original coordinates
		for(Element element : this.getElements()) {
			element.deplacerDe(x0, y0);
		}
	}

	public String toString() {
		String toString = "";
		for(Element element : elements) {
			toString += "	" + element.toString()+"\n";
		}
		return toString;
	}
}