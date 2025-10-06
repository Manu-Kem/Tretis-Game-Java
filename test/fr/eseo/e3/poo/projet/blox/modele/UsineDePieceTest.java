package fr.eseo.e3.poo.projet.blox.modele;
import fr.eseo.e3.poo.projet.blox.modele.pieces.OPiece;
import fr.eseo.e3.poo.projet.blox.modele.pieces.IPiece;
import fr.eseo.e3.poo.projet.blox.modele.pieces.Piece;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * @author	djime_branly
 * @since	27/03/2023
 */
public class UsineDePieceTest {
	@Test
	void testAccesseur() {
		
		Piece piece1 = new OPiece(new Coordonnees(2,3), Couleur.ROUGE);
		UsineDePiece.setMode(0);
		assertEquals(piece1.toString(), UsineDePiece.genererPiece().toString(),": expected");
		Piece piece2 = new IPiece(new Coordonnees(2,3), Couleur.ORANGE);
		UsineDePiece.setMode(0);
		assertEquals(piece2.toString(), UsineDePiece.genererPiece().toString(),": expected");
		
		Piece piece0 = new IPiece(new Coordonnees(2,3), Couleur.JAUNE);
		Piece piece = new IPiece(new Coordonnees(2,3), Couleur.BLEU);
		Piece piece3 = new OPiece(new Coordonnees(2,3), Couleur.ORANGE);
		UsineDePiece.setMode(1);
		piece1 = UsineDePiece.genererPiece();
		assertNotEquals(piece0.toString(), UsineDePiece.genererPiece().toString(),": expected");
		assertNotEquals(piece.toString(), UsineDePiece.genererPiece().toString(),": expected");
		assertNotEquals(piece3.toString(), UsineDePiece.genererPiece().toString(),": expected");
		
		UsineDePiece.setMode(2);
		piece0 = UsineDePiece.genererPiece();
	}

}
