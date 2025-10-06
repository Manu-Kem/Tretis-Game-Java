package fr.eseo.e3.poo.projet.blox.modele;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * @author	djime_branly
 * @since	21/03/2023
 */
public class ElementTest {
	
	private static Element element0;
	private static Coordonnees coordonnees;
	private static Couleur couleur;
	private static int abscisse;
	private static int ordonnee;
	
	@BeforeAll
	public static void initAll() {
		coordonnees = new Coordonnees(0, 0);
		couleur = Couleur.values()[0];
		element0 = new Element(coordonnees, couleur);
		abscisse = 1;
		ordonnee = 1;
	}
	
	@Test
	void testConstructeurC() {
		Element element = new Element(coordonnees);
		assertEquals("(0, 0) - ROUGE", element.toString(), "(0, 0) - ROUGE: is expected");
	}
	
	@Test
	void testConstructeurXY() {
		Element element = new Element(abscisse, ordonnee);
		assertEquals("(1, 1) - ROUGE", element.toString(), "(1, 1) - ROUGE: is expected");
	}
	
	@Test
	void testConstructeurXYC() {
		Element element = new Element(abscisse, ordonnee, couleur);
		assertEquals("(1, 1) - ROUGE", element.toString(), "(1, 1) - ROUGE: is expected");
	}
	
	@Test
	void testAccesseur() {
		Element element = new Element(abscisse, ordonnee, couleur);
		assertEquals("(1, 1)", element.getCoordonnees().toString(), "(1, 1): is expected");
	}
	
	@Test
	void testDelta() {
		Element element = new Element(abscisse, ordonnee, couleur);
		element.deplacerDe(1, 1);
		assertEquals("(2, 2)", element.getCoordonnees().toString(), "(2, 2): is expected");
		element.deplacerDe(0, -1);
		assertEquals("(2, 1)", element.getCoordonnees().toString(), "(2, 1): is expected");
	}
	
	@Test
	void testMutateur() {
		Element element = new Element(coordonnees);
		element.setCoordonnees(new Coordonnees(1, 1));
		//Element element1 = new Element(coordonnees);
		element.setCouleur(Couleur.ROUGE);
		assertEquals("(1, 1) - ROUGE", element.toString(), "(0, 0) - ROUGE: is expected");
	}
	
	@Test
	void testEquals() {
		Element element = new Element(coordonnees, couleur);
		Element element1 = new Element(coordonnees, couleur);
		assertTrue("true is expected", element0.equals(element));
		assertEquals(true, element.equals(element), "True is expected");
		assertFalse("false is expected", element.equals(null));
		assertFalse("false is expected", element.equals(Couleur.ROUGE));
		assertTrue("false is expected", element.equals(element1));
		
	}
	
	@Test
	void testHashCode() {
		//Element element= new Element(coordonnees, couleur);
		int code = element0.hashCode();
		assertEquals(code, element0.hashCode(), ": is expected");
	}
}
