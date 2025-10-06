package fr.eseo.e3.poo.projet.blox.modele.pieces;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import fr.eseo.e3.poo.projet.blox.modele.Coordonnees;
import fr.eseo.e3.poo.projet.blox.modele.Couleur;
import fr.eseo.e3.poo.projet.blox.modele.Puits;

/**
 * @author	djime_branly
 * @since	24/03/2023
 */
public class IPieceTest {

	private static Coordonnees coordonnees;
	private static Coordonnees coordonnees1;
	private static Puits puits;
	private static Couleur couleur;
	private static int abscisse;
	private static int ordonnee;
	
	@BeforeAll
	public static void initAll() {
		coordonnees = new Coordonnees(0, 0);
		coordonnees1 = new Coordonnees(3, 3);
		couleur = Couleur.values()[0];
		abscisse = 1;
		ordonnee = 1;
		puits = new Puits();
	}

	
	@Test
	void testConstructeurC() {
		IPiece ipiece = new IPiece(coordonnees, couleur);
		ipiece.setElements(coordonnees, couleur);
		assertEquals(4, 
				ipiece.getElements().size(), "4: is expected");
	}
	
	@Test
	void testAccesseur() {
		IPiece ipiece = new IPiece(coordonnees, couleur);
		ipiece.setElements(coordonnees, couleur);
		assertEquals("IPiece :\n	(0, 0) - ROUGE\n	(0, 1) - ROUGE\n	(0, -1) - ROUGE\n	(0, -2) - ROUGE\n", 
				ipiece.toString(), "//: is expected");
		ipiece.setPosition(abscisse, ordonnee);
		assertEquals("IPiece :\n\t(1, 1) - ROUGE\n\t(1, 2) - ROUGE\n\t(1, 0) - ROUGE\n\t(1, -1) - ROUGE\n", 
				ipiece.toString(), "//: is expected");
	}
	
	@Test
	void testAccesseurPuits() {
		IPiece ipiece = new IPiece(coordonnees, couleur);
		ipiece.setPuits(puits);
		assertEquals(puits.toString(), ipiece.getPuits().toString(), " :expected");
	}
	
	@Test
	void testCouleur() {
		IPiece ipiece = new IPiece(coordonnees, couleur);
		assertEquals(couleur.getCouleurPourAffichage(), ipiece.getCouleur(), " :expected");
	
		Throwable exception2 = assertThrows(
	            IllegalArgumentException.class, () -> {
	            	IPiece ipiece1 = new IPiece(coordonnees, couleur);
	                ipiece1.deplacerDe(1, -1);
	            }
	    );
	 
	    assertEquals("No such movement", exception2.getMessage());
	}
	
	@Test
	void testRotations() {
		IPiece ipiece = new IPiece(coordonnees1, couleur);
		Piece piece = new IPiece(coordonnees1, couleur);
		ipiece.tourner(true);
		assertNotEquals(piece.toString(), ipiece.toString(), " :expected");
		
		ipiece.tourner(false);
		assertNotEquals(piece.toString(), ipiece.toString(), " :expected");
		
	}
}
