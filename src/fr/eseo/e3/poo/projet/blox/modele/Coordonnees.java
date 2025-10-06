/**
 * 
 */
package fr.eseo.e3.poo.projet.blox.modele;

import java.util.Objects;

/**
 * @author	djime_branly
 * @since	21/03/2023
 */
public class Coordonnees {
	//Atributs 
	private int abscisse;
	private int ordonnee;
	
	//Constructeur
	public Coordonnees(int abscisse, int ordonnee) {
		this.abscisse = abscisse;
		this.ordonnee = ordonnee;
	}
	
	//Accesseurs et mutateurs 
	public int getAbscisse() {
		return this.abscisse;
	}
	public int getOrdonnee() {
		return this.ordonnee;
	}
	public void setAbscisse(int abscisse) {
		this.abscisse = abscisse;
	}
	public void setOrdonnee(int ordonnee) {
		this.ordonnee = ordonnee;
	}
	
	//Méthode versChaine
	public String toString() {
		return "(" + this.getAbscisse() + ", " + this.getOrdonnee() + ")";
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(abscisse, ordonnee);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Coordonnees other = (Coordonnees) obj;
		return abscisse == other.abscisse && ordonnee == other.ordonnee;
	}
	
	
}
