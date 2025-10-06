package fr.eseo.e3.poo.projet.blox.modele;
import fr.eseo.e3.poo.projet.blox.vue.VuePuits;
import fr.eseo.e3.poo.projet.blox.modele.pieces.*;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;


/**
 * @author	djime_branly
 * @since	23/03/2023
 */
public class PuitsTest {

	private static int largeur;
    private static int profondeur;
    //private static Piece pieceActuelle;
    private static Piece pieceSuivante;
    private static Piece pieceSuivante1;
    private static Puits puits;
	
	@BeforeAll
	public static void initAll() {
		largeur = 10;
		profondeur = 15;
		//pieceActuelle = new OPiece(new Coordonnees(0, 0), Couleur.ROUGE);
		pieceSuivante = new OPiece(new Coordonnees(0, 0), Couleur.ROUGE);
		pieceSuivante1 = new OPiece(new Coordonnees(0, 1), Couleur.ROUGE);
	}

	
	@Test
	void testConstructeur() {
		puits = new Puits(10, 15);
		puits.getLargeur();
		assertEquals(largeur, puits.getLargeur(), "10: is expected");
		puits.getProfondeur();
		assertEquals(profondeur, puits.getProfondeur(), "15: is expected");
	}
	
	@Test
	void testConstructeur1() {
		puits = new Puits();
		puits.getLargeur();
		assertEquals(12, 
				puits.getLargeur(), "15: is expected");
		puits.getProfondeur();
		assertEquals(20, 
				puits.getProfondeur(), "15: is expected");
	}
	
	@Test
	void testConstructeur4Int() {
		puits = new Puits(10,15, 21, 3);
		puits.getLargeur();
		assertEquals(10, 
				puits.getLargeur(), "15: is expected");
		Tas tas = new Tas(puits);
		puits.setTas(tas);
		assertEquals(tas, 
				puits.getTas(), "15: is expected");
	}
	
	@Test
	void testMutateur0() {
		puits = new Puits();
		puits.setLargeur(largeur);
		assertEquals(largeur, 
				puits.getLargeur(), "15: is expected");
		puits.setProfondeur(profondeur);
		assertEquals(profondeur, 
				puits.getProfondeur(), "15: is expected");
		
		assertEquals("Puits : Dimension 10 x 15\n"
				+ "Piece Actuelle : <aucune>\n"
				+ "Piece Suivante : <aucune>\n" , 
			puits.toString(), "Show me");
	}
	
	@Test
	void testProperty() {
		VuePuits vuePuits = new VuePuits(puits);
		puits.addPropertyChangeListener(vuePuits);
		puits.removePropertyChangeListener(vuePuits);
		puits.setPieceSuivante(UsineDePiece.genererPiece());
		puits.setPieceSuivante(UsineDePiece.genererPiece());
		//puits.gravite();
		//puits.gererCollision();
		assertEquals(largeur, 
				puits.getLargeur(), "15: is expected");
	}
	
	
	@Test
	void testMutateur1() {
		puits.setPieceSuivante(pieceSuivante);
		//pieceActuelle = pieceSuivante;
		assertEquals(pieceSuivante, puits.getPieceSuivante(), "Show me");
		puits.setPieceSuivante(pieceSuivante1);
	}
	
	@Test
	void testToString() {
		puits = new Puits();
		puits.setPieceSuivante(pieceSuivante);
		assertEquals("Puits : Dimension 12 x 20\n"
					+ "Piece Actuelle : <aucune>\n"
					+ "Piece Suivante : " + pieceSuivante.toString(), 
				puits.toString(), "Show me");
		puits.setPieceSuivante(pieceSuivante1);
		assertEquals("Puits : Dimension 12 x 20\n"
				+ "Piece Actuelle : " + pieceSuivante.toString()
				+ "Piece Suivante : " + pieceSuivante1.toString(), 
			puits.toString(), "Show me1");
	}
	
	@Test
	public void testErrorArgument() {
	 
	    Throwable exception = assertThrows(
	            IllegalArgumentException.class, () -> {
	                puits = new Puits(4, 14);
	            }
	    );
	 
	    assertEquals("Message d'erreur", exception.getMessage());
	    
	    Throwable exception1 = assertThrows(
	            IllegalArgumentException.class, () -> {
	                puits.setLargeur(16);
	            }
	    );
	 
	    assertEquals("Message d'erreur", exception1.getMessage());
	    
	    Throwable exception2 = assertThrows(
	            IllegalArgumentException.class, () -> {
	                puits.setProfondeur(26);
	            }
	            
	    );
	 
	    assertEquals("Message d'erreur", exception2.getMessage());
	    

	    Throwable exception3 = assertThrows(
	            IllegalArgumentException.class, () -> {
	            	puits = new Puits(7, 9, 10, 2);
	            }
	    );
	 
	    assertEquals("Message d'erreur", exception3.getMessage());
	    
	    Puits puits3 = new Puits(10, 15, 10, 2);
	    Tas tas = new Tas(puits3, 20);
	    assertTrue(tas.getPuits().equals(puits3));
	    //assertTrue(tas.getNbLignes()==puits3.getTas().getNbLignes());
	}
}
