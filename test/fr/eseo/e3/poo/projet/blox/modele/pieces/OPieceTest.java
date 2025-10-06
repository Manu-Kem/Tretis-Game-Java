package fr.eseo.e3.poo.projet.blox.modele.pieces;
import fr.eseo.e3.poo.projet.blox.modele.Puits;

//import static org.junit.Assert.assertFalse;
//import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import fr.eseo.e3.poo.projet.blox.modele.Coordonnees;
import fr.eseo.e3.poo.projet.blox.modele.Couleur;
//import fr.eseo.e3.poo.projet.blox.modele.Element;;

/**
 * @author	djime_branly
 * @since	24/03/2023
 */
public class OPieceTest {
	private static Coordonnees coordonnees;
	private static Couleur couleur;
	private static Puits puits;
	private static int abscisse;
	private static int ordonnee;
	private static OPiece opiece;
	
	@BeforeAll
	public static void initAll() {
		coordonnees = new Coordonnees(0, 0);
		couleur = Couleur.values()[0];
		opiece = new OPiece(coordonnees, couleur);
		abscisse = 1;
		ordonnee = 1;
		puits = new Puits();
	}

	
	@Test
	void testConstructeurC() {
		opiece.setElements(coordonnees, couleur);
		assertEquals(4, opiece.getElements().size(), "4: is expected");
	}
	
	@Test
	void testAccesseur() {
		opiece.setElements(coordonnees, couleur);
		assertEquals("OPiece :\n\t(0, 0) - ROUGE\n\t(1, 0) - ROUGE\n\t(0, -1) - ROUGE\n\t(1, -1) - ROUGE\n", 
				opiece.toString(), "//: is expected");
		opiece.setPosition(abscisse, ordonnee);
		assertEquals("OPiece :\n\t(1, 1) - ROUGE\n\t(2, 1) - ROUGE\n\t(1, 0) - ROUGE\n\t(2, 0) - ROUGE\n", 
				opiece.toString(), "//: is expected");
		//assertEquals( , opiece.toString(), "4: is expected");
	}
	
	@Test
	void testAccesseurPuits() {
		opiece.setPuits(puits);
		assertEquals(puits.toString(), opiece.getPuits().toString(), " :expected");
	}
	
	@Test
	void testCouleur() {
		OPiece opiece = new OPiece(coordonnees, couleur);
		assertEquals(couleur.getCouleurPourAffichage(), opiece.getCouleur(), " :expected");
	
		Throwable exception2 = assertThrows(
	            IllegalArgumentException.class, () -> {
	            	OPiece opiece1 = new OPiece(coordonnees, couleur);
	                opiece1.deplacerDe(1, -1);
	            }
	    );
		
		assertEquals("No such movement", exception2.getMessage());
	}
	
	@Test
	void testRotationsDeplacement() {
		OPiece opiece = new OPiece(coordonnees, couleur);
		Piece piece = new OPiece(coordonnees, couleur);
		opiece.tourner(true);
		assertEquals(piece.toString(), opiece.toString(), " :expected");
		
		opiece.tourner(true);
		assertEquals(piece.toString(), opiece.toString(), " :expected");
		
		opiece.deplacerDe(0, 1);
		System.out.print(opiece.toString());
		assertEquals("OPiece :\n"
				+ "	(0, 1) - ROUGE\n"
				+ "	(1, 1) - ROUGE\n"
				+ "	(0, 0) - ROUGE\n"
				+ "	(1, 0) - ROUGE\n", opiece.toString(), " :expected");
	}
}
