/**
 * 
 */
package fr.eseo.e3.poo.projet.blox.vue;

import fr.eseo.e3.poo.projet.blox.modele.Puits;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * @author	djime_branly
 * @since	31/03/2023
 */
public class VuePuitsTest {

	private static Puits puits, puits1;
	private static VuePuits vuePuits;
	private static int taille;
	@BeforeAll
	public static void initAll() {
		puits = new Puits();
		puits1 = new Puits(15,15);
		vuePuits = new VuePuits(puits);
		taille = 15;  
	}
	
	
	@Test
	public void testConstructeurAccesseur() {
		assertEquals(puits, vuePuits.getPuits(), ": is expected");
		vuePuits.setTaille(taille);
		assertEquals(taille, vuePuits.getTaille(), ": is expected");
		
		vuePuits.setPuits(puits1);
		assertEquals(puits1, vuePuits.getPuits(), ": is expected");
		
		
		
	}
	

}
