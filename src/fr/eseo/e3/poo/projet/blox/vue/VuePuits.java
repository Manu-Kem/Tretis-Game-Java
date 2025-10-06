
/**
 * 
 */
package fr.eseo.e3.poo.projet.blox.vue;
import fr.eseo.e3.poo.projet.blox.controleur.PieceRotation;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import fr.eseo.e3.poo.projet.blox.controleur.Gravite;
import fr.eseo.e3.poo.projet.blox.controleur.PieceDeplacement;
import fr.eseo.e3.poo.projet.blox.modele.Puits;
import fr.eseo.e3.poo.projet.blox.modele.pieces.Piece;


import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Graphics;
import java.awt.Dimension;

/**
 * @author	branly_djime
 * @@since	23/03/2023
 *
 */ 
//@SuppressWarnings("serial")
public class VuePuits extends JPanel implements PropertyChangeListener{

	private static final long serialVersionUID = 1L;
	 
	private VueTas vueTas;
	public static final int TAILLE_PAR_DEFAUT = 15;
    private Puits puits;
    private int taille;
    private VuePiece vuePiece;
    
    public VuePuits(Puits puits){
    	this(puits, VuePuits.TAILLE_PAR_DEFAUT);
    } 
    public VuePuits(Puits puits, int taille){
        this.taille = taille; 
        this.puits = puits;
        Dimension dimension = new Dimension(this.taille*getPuits().getLargeur(),this.taille*getPuits().getProfondeur());
        super.setPreferredSize(dimension);
        super.setBackground(Color.WHITE);
        this.puits.addPropertyChangeListener(this);
        PieceDeplacement pieceDeplacement = new PieceDeplacement(this, puits);
        PieceRotation pieceRotation = new PieceRotation(this);
        addMouseListener(pieceRotation);
        addMouseMotionListener(pieceDeplacement);
        addMouseListener(pieceDeplacement);
        addMouseWheelListener(pieceDeplacement);
        this.vueTas = new VueTas(this);
        puits.setTas(vueTas.getTas());
        @SuppressWarnings("unused")
		Gravite gravite = new Gravite(this);
        this.setVuePiece(null);
    }
    public Puits getPuits(){
        return this.puits;
    }
    public int getTaille(){
        return this.taille;
    }
    public void setPuits(Puits puits){
        this.puits = puits;
    	Dimension dimension = new Dimension(this.getTaille()*getPuits().getLargeur(), this.getTaille()*getPuits().getProfondeur());
        super.setPreferredSize(dimension);
    }
    public void setTaille(int taille){
    	this.taille = taille;
    	Dimension dimension = new Dimension(this.taille*getPuits().getLargeur(), this.taille*getPuits().getProfondeur());
        super.setPreferredSize(dimension);
    }
    
    private void setVuePiece(VuePiece vuePiece) {
    	this.vuePiece = vuePiece;
    }
    
    public VuePiece getVuePiece() {
    	return this.vuePiece;
    }
	    
    public void propertyChange(PropertyChangeEvent event) {
    	if(event.getPropertyName().equals(Puits.MODIFICATION_PIECE_ACTUELLE) 
    			/*|| event.getPropertyName().equals(PieceDeplacement.DEPLACER_PIECE) 
    			||  event.getPropertyName().equals(PieceDeplacement.ROULER_PIECE)
    			||  event.getPropertyName().equals(PieceRotation.ROTATION_PIECE)*/) {
    		
    		Piece piece = (Piece)event.getNewValue();
    		piece.setPuits(this.getPuits());
    		this.setVuePiece(new VuePiece(piece, this.taille));
    		repaint();
    	}
    }
    
    public void setVueTas(VueTas vueTas) {
    	this.vueTas = vueTas;
    }
    
    public VueTas getVueTas() {
    	return this.vueTas;
    }
    
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2D = (Graphics2D)g.create();
        super.setBackground(Color.WHITE);
        g2D.setPaint(Color.LIGHT_GRAY);
        
        int dimX = this.getTaille()*getPuits().getLargeur(); 
        int dimY = this.getTaille()*getPuits().getProfondeur();
        for (int i = 0; i < dimX ; i++) {
            g2D.drawLine(i * this.getTaille(), 0, i * this.getTaille(), dimY);
        }
        for (int i = 0; i < dimY; i++) {
            g2D.drawLine(0,  i*this.getTaille(), dimX, i * this.getTaille());
        }
        if(getVueTas()!=null) {
        	getVueTas().afficher(g2D);
        }
        if(getVuePiece()!=null) {
        	getVuePiece().afficherPiece(g2D);
        }
        repaint();
        g2D.dispose();
    }
}
