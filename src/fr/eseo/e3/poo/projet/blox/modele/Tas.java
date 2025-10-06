/**
 * 
 */
package fr.eseo.e3.poo.projet.blox.modele;
import java.util.Random;

import fr.eseo.e3.poo.projet.blox.modele.pieces.Piece;

/**
 * @author	branly_djime
 * @since	05/04/2023
 */
public class Tas {

	private Element[][] elements;
	private Puits puits;
	static boolean lineFull = true;
	public Tas(Puits puits) {
		this.puits = puits;
		this.elements = new Element[puits.getProfondeur()][puits.getLargeur()];
	}
	 
	public Tas(Puits puits, int nbElements) {
		this(puits);
		int nbLignes = nbElements/puits.getLargeur()+1;
		
		if(nbElements>getPuits().getLargeur()*nbLignes) {
			throw new IllegalArgumentException("Error caught");
		}
		this.construireTas(nbElements, nbLignes, new Random());
		
	}
	 
	public Tas(Puits puits, int nbElements, int nbLignes) {
		this(puits);
		
		if(nbElements>getPuits().getLargeur()*nbLignes) {
			throw new IllegalArgumentException("Error caught");
		}
		this.construireTas(nbElements, nbLignes, new Random());
	
	} 
	
	public Puits getPuits() {
		return this.puits;
	}
	
	public Element[][] getElements(){
		return this.elements;
	}
	
	public void ajouterElements(Piece piece) {
		for(Element element : piece.getElements()) {
			int x = element.getCoordonnees().getAbscisse();
			int y = element.getCoordonnees().getOrdonnee();
			this.elements[y][x] = element;
		}
		this.clearBottomLine();
	}

	private void construireTas(int nbElements, int nbLignes, Random rand) {
		if(nbElements!=0 && 
				nbElements>=getPuits().getLargeur()*nbLignes) {
			throw new IllegalArgumentException("Error caught");
		}
		int elementsPlace = 0;
		do{
			int y = getPuits().getProfondeur() - (1+rand.nextInt(nbLignes));
			int x = rand.nextInt(getPuits().getLargeur());
			if(this.elements[y][x]==null) {
				int indiceCouleur = rand.nextInt(Couleur.values().length);
				this.elements[y][x] = new Element(new Coordonnees(x,y), Couleur.values()[indiceCouleur]);
				System.out.println(elements[y][x].toString());
				elementsPlace++;
			}
		}while(elementsPlace!=nbElements);
	}	
	
	public void clearBottomLine() {
		int i = 0; boolean full = true;
		while(i<this.getPuits().getLargeur() && full) {
			full &= (this.getElements()[this.getPuits().getProfondeur()-1][i]!=null);
			i++;
			System.out.println(full);
		}
		if(full) {
			
		}
	}
}
