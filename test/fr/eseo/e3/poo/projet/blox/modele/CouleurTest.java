package fr.eseo.e3.poo.projet.blox.modele;
import java.awt.Color;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * @author	djime_branly
 * @since	21/03/2023
 */ 
public class CouleurTest {

	private static Color color = Color.RED;
	private static Couleur couleur;
	
	@BeforeAll
	public static void initAll() {
		couleur = Couleur.ROUGE;
	}
	
	@Test
	void testConstructeurC() {
		assertEquals(color, couleur.getCouleurPourAffichage(), ": is expected");
	}
}
