package fr.eseo.e3.poo.projet.blox.modele;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import fr.eseo.e3.poo.projet.blox.modele.pieces.Piece;

/**
 * @author	djime_branly
 * @since	23/03/2023 
 */
public class Puits{
	private Tas tas;
	public boolean stop = false;
    public static final int LARGEUR_PAR_DEFAUT      = 12;
    public static final int PROFONDEUR_PAR_DEFAUT   = 20;
    public static final String MODIFICATION_PIECE_ACTUELLE = "Actuelle";
    public static final String MODIFICATION_PIECE_SUIVANTE = "Suivante";
    
    private int largeur;
    private int profondeur;
    private Piece pieceActuelle; 
    private Piece pieceSuivante;
    private PropertyChangeSupport pcs;  
 
    public Puits(){
        this.largeur = Puits.LARGEUR_PAR_DEFAUT;
        this.profondeur= Puits.PROFONDEUR_PAR_DEFAUT;
        pcs = new PropertyChangeSupport(this);
        tas = new Tas(this);
    }
    public Puits(int largeur, int hauteur){ 
    	if((largeur<5 || largeur>15) || (hauteur<15 || hauteur>25)) {
    		throw new IllegalArgumentException("Message d'erreur");
    	}
		this.largeur = largeur;
        this.profondeur= hauteur;
        pcs = new PropertyChangeSupport(this);
        tas = new Tas(this);
    }
    
    public Puits(int largeur, int hauteur, int nbElements, int nbLignes) {
    	if((largeur<5 || largeur>15) || (hauteur<15 || hauteur>25)) {
    		throw new IllegalArgumentException("Message d'erreur");
    	}
		this.largeur = largeur;
        this.profondeur= hauteur;
        tas  = new Tas(this, nbElements, nbLignes);
        pcs = new PropertyChangeSupport(this);
    }
    public Piece getPieceActuelle(){
        return this.pieceActuelle;
    }
    public Piece getPieceSuivante(){
        return this.pieceSuivante;
    }
    public int getProfondeur(){
        return  this.profondeur;
    }
    public int getLargeur(){
        return  this.largeur;
    } 
    public void setPieceSuivante(Piece pieceSuivante){
    	Piece pieceTemp;
    	if(this.pieceSuivante!=null) {
    		pieceTemp = this.pieceActuelle;
    		this.pieceActuelle = this.pieceSuivante;
    		this.pieceActuelle.setPosition(getLargeur()/2, -4);
    		pcs.firePropertyChange(MODIFICATION_PIECE_ACTUELLE, pieceTemp, this.pieceActuelle);
    	}
    	pieceTemp = this.pieceSuivante;
		this.pieceSuivante = pieceSuivante;
		pcs.firePropertyChange(MODIFICATION_PIECE_SUIVANTE, pieceTemp, pieceSuivante);
		
    } 
    public void setProfondeur(int profondeur){
    	if(profondeur<15 || profondeur>25) {
    		throw new IllegalArgumentException("Message d'erreur");
    	}
        this.profondeur = profondeur;
    }
    public void setLargeur(int largeur){
    	if((largeur<5 || largeur>15)) {
    		throw new IllegalArgumentException("Message d'erreur");
    	}
        this.largeur = largeur;
    }
    
    public void addPropertyChangeListener(PropertyChangeListener listener) {
    	pcs.addPropertyChangeListener(listener);
    }
    
    public void removePropertyChangeListener(PropertyChangeListener listener) {
    	pcs.removePropertyChangeListener(listener);
    }
    
    public Tas getTas() {
    	return this.tas;
    }
    
    public void setTas(Tas tas) {
    	this.tas = tas;
    } 
    
    public void gererCollision() {
    	this.getTas().ajouterElements(this.pieceActuelle);
    	this.setPieceSuivante(UsineDePiece.genererPiece());
    }
    
    public void gravite() {
		try {
			int x = this.getPieceActuelle().getElements().get(0).getCoordonnees().getAbscisse();
			int x1 = this.getPieceActuelle().getElements().get(1).getCoordonnees().getAbscisse();
			int x2 = this.getPieceActuelle().getElements().get(2).getCoordonnees().getAbscisse();
			int x3 = this.getPieceActuelle().getElements().get(3).getCoordonnees().getAbscisse();
			int y = this.getPieceActuelle().getElements().get(0).getCoordonnees().getOrdonnee();
			for(Element element : this.pieceActuelle.getElements()) {	
				int yP = element.getCoordonnees().getOrdonnee();
				y = (y>yP)?y:yP; 
			}
			if(y!=this.getProfondeur()-1){
				this.pieceActuelle.deplacerDe(0, 1);
				if((y>0 && this.getTas().getElements()[y+1][x]!=null)) {
					this.gererCollision();
				}else if((y>0 && this.getTas().getElements()[y+1][x1]!=null)) {
					this.gererCollision();
				}else if((y>0 && this.getTas().getElements()[y+1][x2]!=null)) {
					this.gererCollision();
				}else if((y>0 && this.getTas().getElements()[y+1][x]!=null)) {
					this.gererCollision();
				}
			}else {
				this.gererCollision();
			}
			
		} catch (BloxException e) {
			System.err.println("Arrived at the Tas already");
		}
    }
    
    public String toString(){
        String toString = "Puits : Dimension " + this.getLargeur() + " x " + this.getProfondeur();
        String pieceA = "\nPiece Actuelle : ";
        String pieceS = "Piece Suivante : ";
        if(this.getPieceActuelle() == null){
            pieceA += "<aucune>\n"; 
        }else{
            pieceA += this.getPieceActuelle().toString();
        }
        if(this.getPieceSuivante() == null){
            pieceS += "<aucune>\n"; 
        }
        else{
            pieceS += this.getPieceSuivante().toString();
        }
        toString += pieceA + pieceS; 
        return toString;
    }
}
