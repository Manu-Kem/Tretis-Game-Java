/**
 * 
 */
package fr.eseo.e3.poo.projet.blox.vue;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import javax.swing.JPanel;
import fr.eseo.e3.poo.projet.blox.modele.Puits;
import fr.eseo.e3.poo.projet.blox.modele.pieces.Piece;

/**
 * @author	branly_djime
 * @since	17/04/2023
 *
 */
public class PanneauInformation extends JPanel implements PropertyChangeListener{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final int TAILLE_PIXEL_PAR_DEFAUT = 70;
	private int taille;
	private Puits puits;
	private VuePiece vuePiece;
	public PanneauInformation(Puits puits) {
		this.puits = puits;
		this.taille = TAILLE_PIXEL_PAR_DEFAUT;
		Dimension dimension = new Dimension(this.taille,this.taille);
        super.setPreferredSize(dimension);
        super.setBackground(Color.WHITE);
        this.puits.addPropertyChangeListener(this);
	}
	@Override
	public void propertyChange(PropertyChangeEvent event) {
		if(event.getPropertyName().equals(Puits.MODIFICATION_PIECE_SUIVANTE)) {
    		Piece piece = (Piece)event.getNewValue();
    		this.vuePiece = new VuePiece(piece, 10);
    		repaint();
    	}
	}
	
	protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2D = (Graphics2D)g.create();
        super.setBackground(Color.WHITE);
        g2D.setPaint(Color.LIGHT_GRAY);
        g2D.drawLine(0 * this.taille, 0, 0 * this.taille,  this.taille*puits.getProfondeur());
        if(this.vuePiece!=null) {
        	this.vuePiece.afficherPiece(g2D);
        }
       
        repaint();
        g2D.dispose();
        
    }

}
