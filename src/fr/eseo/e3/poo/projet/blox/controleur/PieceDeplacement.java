/**
 * 
 */
package fr.eseo.e3.poo.projet.blox.controleur;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import fr.eseo.e3.poo.projet.blox.modele.BloxException;
//import fr.eseo.e3.poo.projet.blox.modele.BloxException;
import fr.eseo.e3.poo.projet.blox.modele.Puits;
import fr.eseo.e3.poo.projet.blox.vue.VuePuits;
import fr.eseo.e3.poo.projet.blox.modele.pieces.Piece;

/**
 * @author	branly_djime
 * @since	02/04/2023
 */ 
public class PieceDeplacement extends MouseAdapter{
	
	public static final String ROULER_PIECE = "wheeled"; 
	public static final String DEPLACER_PIECE = "moved"; 
	
	private PropertyChangeSupport pcs;
	private VuePuits vuePuits;
	private Puits puits;
	private static int mousePos=-1;
	
	public PieceDeplacement(VuePuits vuePuits) {
		this.vuePuits = vuePuits;
		this.puits = vuePuits.getPuits();
		pcs = new PropertyChangeSupport(this);
	}

	public PieceDeplacement(VuePuits vuePuits, Puits puits) {
		this.vuePuits = vuePuits;
		this.puits = puits;
		pcs = new PropertyChangeSupport(this);
	}
 
	@Override
	public void mouseDragged(MouseEvent e) {
		
	}
 
	@Override
	public void mouseMoved(MouseEvent e) { 
		Piece pieceTemp;
		if(this.getPuits().getPieceActuelle()!=null) {
			if(mousePos==-1) {
				mousePos = e.getX()/this.getVuePuits().getTaille();
			}else {
				int diff = e.getX()/this.getVuePuits().getTaille() - mousePos;
				int dif = (diff!=0)? Math.abs(diff)/diff : diff;
				if(diff!=0) {
					pieceTemp = this.getPuits().getPieceActuelle();	
					try {
						this.getPuits().getPieceActuelle().deplacerDe(dif,0);
					} catch (BloxException e1) {
						System.err.println(e1.getMessage());
					}
					pcs.firePropertyChange(DEPLACER_PIECE, pieceTemp,  this.getPuits().getPieceActuelle());
				}
				mousePos = e.getX()/this.getVuePuits().getTaille();
			}
		}
		vuePuits.repaint();
	}

	
	@Override
	public void mouseEntered(MouseEvent e) {
		mousePos=-1; 
		System.out.println("Entered");
	}

	@Override
	public void mouseWheelMoved(MouseWheelEvent e) { 
		Piece pieceTemp;
		if(this.getPuits().getPieceActuelle()!=null) {
			if(e.getWheelRotation()>0) {
				pieceTemp = this.getPuits().getPieceActuelle();
				try {
					this.getPuits().getPieceActuelle().deplacerDe(0, e.getWheelRotation());
				} catch (BloxException e1) {
					System.err.println(e);
				}	
				pcs.firePropertyChange(ROULER_PIECE, pieceTemp,  this.getPuits().getPieceActuelle());
			}
		}
	}
	
	public VuePuits getVuePuits() {
		return vuePuits;
	}

	public void setVuePuits(VuePuits vuePuits) {
		this.vuePuits = vuePuits;
	}

	public Puits getPuits() {
		return puits;
	}

	public void setPuits(Puits puits) {
		this.puits = puits;
	}

    public void addPropertyChangeListener(PropertyChangeListener listener) {
    	pcs.addPropertyChangeListener(listener);
    }
    
    public void removePropertyChangeListener(PropertyChangeListener listener) {
    	pcs.removePropertyChangeListener(listener);
    }

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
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
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

}
