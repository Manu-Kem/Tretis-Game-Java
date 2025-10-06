package fr.eseo.e3.poo.projet.blox.modele;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;

/**
 * @author	djime_branly
 * @since	21/03/2023
 */
public class CoordonneesTest {
	private static Coordonnees coordonnees;
	private static int abscisse;
	private static int ordonnee;
	
	@BeforeAll
	public static void initAll() {
		coordonnees = new Coordonnees(0, 0);
		abscisse = 1;
		ordonnee = 1;
	}
	
	@Test
	void testConstructeurC() {
		Coordonnees coordonnees = new Coordonnees(0, 0);
		assertEquals("(0, 0)", coordonnees.toString(), "(0, 0): is expected");
	}
	
	@Test
	void testMutateur() {
		coordonnees.setAbscisse(abscisse);
		coordonnees.setOrdonnee(ordonnee);
		assertEquals("(1, 1)", coordonnees.toString(), "(1, 1): is expected");
	}

	@Test
	void testEquals() {
		Coordonnees coordonnees1 = new Coordonnees(0, 0);
		Coordonnees coordonnees2 = new Coordonnees(1, 0);
		assertTrue("true is expected", coordonnees1.equals(coordonnees));
		assertEquals(true, coordonnees.equals(coordonnees), "True is expected");
		assertFalse("false is expected", coordonnees1.equals(null));
		assertFalse("false is expected", coordonnees1.equals((Object)(Couleur.ROUGE)));
		assertFalse("false is expected", coordonnees2.equals(coordonnees));
		
	}
	
	@Test
	void testHashCode() {
		//Coordonnees coordonnees1 = new Coordonnees(0, 0);
		assertEquals(961, coordonnees.hashCode(), "961: is expected");
	}
}
