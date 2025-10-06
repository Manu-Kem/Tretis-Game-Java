/**
 * 
 */
package fr.eseo.e3.poo.projet.blox.vue;
import fr.eseo.e3.poo.projet.blox.modele.pieces.Piece;
import java.awt.Color;
import java.awt.Graphics2D;


/**
 * @author	djime_branly
 * @since	28/03/2023
 */
public class VuePiece {
	
	public static final double MULTIPLIER_TEINTE = 0.6;
	private final int taille;
	private final Piece piece;
	
	public VuePiece(Piece piece, int taille) {
		this.taille = taille;
		this.piece = piece;
	}
	public Color teinte(Color color) {
		int r = color.getRed(); 
		int g = color.getGreen();
		int b = color.getBlue();
		r += (int)(255-r)*MULTIPLIER_TEINTE;
		g += (int)(255-g)*MULTIPLIER_TEINTE;
		b += (int)(255-b)*MULTIPLIER_TEINTE;
		return new Color(r,g,b);
	} 
	
	public void afficherPiece(Graphics2D g2D) {
		int x, y;
		for(int i = 0; i<4; i++) {
			x = this.taille * piece.getElements().get(i).getCoordonnees().getAbscisse();
			y = this.taille * piece.getElements().get(i).getCoordonnees().getOrdonnee();
			if(i==0) {
				g2D.setColor(teinte(piece.getCouleur()));
				g2D.fill3DRect(x, y, this.taille, this.taille, true);
			}else {		
				g2D.setColor(piece.getCouleur());
				g2D.fill3DRect(x, y, this.taille, this.taille, true);
			}
		}
	}
}
