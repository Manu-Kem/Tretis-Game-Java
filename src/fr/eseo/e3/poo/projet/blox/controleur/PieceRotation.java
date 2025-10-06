/**
 * 
 */
package fr.eseo.e3.poo.projet.blox.controleur;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import javax.swing.*;

import fr.eseo.e3.poo.projet.blox.modele.BloxException;
//import fr.eseo.e3.poo.projet.blox.modele.BloxException;
import fr.eseo.e3.poo.projet.blox.modele.Puits;
import fr.eseo.e3.poo.projet.blox.modele.pieces.Piece;
import fr.eseo.e3.poo.projet.blox.vue.VuePuits;

/**
 * @author branly_djime
 * @since  05/04/2023
 */
public class PieceRotation  extends MouseAdapter{
	
	public static final String ROTATION_PIECE = "rotation";
	
	private PropertyChangeSupport pcs;
	private VuePuits vuePuits; 
	private Puits puits;
	
	public PieceRotation(VuePuits vuePuits) {
		this.vuePuits = vuePuits;
		this.puits = vuePuits.getPuits();
		pcs = new PropertyChangeSupport(this);
	}
	
	public PieceRotation(VuePuits vuePuits, Puits puits) {
		this.vuePuits = vuePuits;
		this.puits = puits;
		pcs = new PropertyChangeSupport(this);
	}
	
	public VuePuits getVuePuits() {
		return this.vuePuits;	
	}
	
	public Puits getPuits() {
		return this.puits;	
	}
	
	public void turn(boolean sens) {
		Piece pieceTemp;
		pieceTemp = this.getPuits().getPieceActuelle();
		try {
			this.getPuits().getPieceActuelle().tourner(sens);
			pcs.firePropertyChange(ROTATION_PIECE, pieceTemp,  this.getPuits().getPieceActuelle());
		} catch (BloxException e1) {
			System.err.println(e1.getMessage());
		}
	}
	@Override  
	public void mouseClicked(MouseEvent e) {
		Piece pieceTemp;
		if(SwingUtilities.isLeftMouseButton(e)) {
			pieceTemp = this.getPuits().getPieceActuelle();
			if(pieceTemp.toString().contains("OPiece")) {
			}else if(pieceTemp.toString().contains("IPiece")) {
				turn(false);
			}else {
				turn(false);
			}

		}else if(SwingUtilities.isRightMouseButton(e)) {
			pieceTemp = this.getPuits().getPieceActuelle();
			if(pieceTemp.toString().contains("OPiece")) {	
			}else if(pieceTemp.toString().contains("IPiece")) {
				turn(true);
			}else {
				turn(true);
			}
		}
	}
	
    public void addPropertyChangeListener(PropertyChangeListener listener) {
    	pcs.addPropertyChangeListener(listener);
    }
    
    public void removePropertyChangeListener(PropertyChangeListener listener) {
    	pcs.removePropertyChangeListener(listener);
    }
 
	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

}
