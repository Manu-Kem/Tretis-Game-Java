/**
 * 
 */
package fr.eseo.e3.poo.projet.blox.modele;

import java.util.Objects;

/**
 * @author	djime_branly
 * @since	21/03/2023
 */
public class Element {
	//Attributs
	private Couleur couleur;
	private Coordonnees coordonnees;
	
	//Constructeurs
	public Element(Coordonnees coordonnees, Couleur couleur) {
		this.coordonnees = coordonnees;
		this.couleur = couleur;
	}
	public Element(int abscisse, int ordonnee, Couleur couleur) {
		this.coordonnees = new Coordonnees(abscisse, ordonnee);
		this.couleur = couleur;
	}
	public Element(int abscisse, int ordonnee) {
		this(abscisse, ordonnee, Couleur.ROUGE);
	}
	public Element(Coordonnees coordonnees) {
		this(coordonnees, Couleur.ROUGE);
	}
	
	public Coordonnees getCoordonnees() {
		return this.coordonnees;
	}
	public Couleur getCouleur() {
		return this.couleur;
	}
	public void setCoordonnees(Coordonnees coordonnees) {
		this.coordonnees = coordonnees;
	}
	public void setCouleur(Couleur couleur) {
		this.couleur = couleur;
	}
	
	public void deplacerDe(int deltaX, int deltaY) {
		int x = getCoordonnees().getAbscisse() + deltaX;
		int y = getCoordonnees().getOrdonnee() + deltaY;
		this.setCoordonnees(new Coordonnees(x, y));
	}
	
	//Méthode versChaine
	public String toString() {
		return this.coordonnees.toString() + " - " + this.getCouleur();
	}
	@Override
	public int hashCode() {
		return Objects.hash(coordonnees, couleur);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Element other = (Element) obj;
		return Objects.equals(coordonnees, other.coordonnees) && couleur == other.couleur;
	}
	
}