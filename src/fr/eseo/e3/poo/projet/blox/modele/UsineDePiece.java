package fr.eseo.e3.poo.projet.blox.modele;
import fr.eseo.e3.poo.projet.blox.modele.pieces.Piece;
import fr.eseo.e3.poo.projet.blox.modele.pieces.SPiece;
import fr.eseo.e3.poo.projet.blox.modele.pieces.TPiece;
import fr.eseo.e3.poo.projet.blox.modele.pieces.ZPiece;
import fr.eseo.e3.poo.projet.blox.modele.pieces.OPiece;
import fr.eseo.e3.poo.projet.blox.modele.pieces.IPiece;
import fr.eseo.e3.poo.projet.blox.modele.pieces.JPiece;
import fr.eseo.e3.poo.projet.blox.modele.pieces.LPiece;

import java.util.Random;


/**
 * @author	djime_branly
 * @since	27/03/2023
 */
public class UsineDePiece{
    public static final int ALEATOIRE_COMPLET = 2;
    public static final int ALEATOIRE_PIECE   = 1;
    public static final int CYCLIC  = 0; 
    private static int mode;
    private static int cyclic =0;
   // private static Piece pieceGeneree = new OPiece(new Coordonnees(2, 3), Couleur.ROUGE);
    
    private UsineDePiece(){} 
     
    public static void setMode(int mode){
        UsineDePiece.mode = mode;
    }
    public static Piece genererPiece(){
    	Piece pieceGeneree;
        Random rand =  new Random();
        if(mode==CYCLIC) {
        	switch(cyclic) { 
        		case 0 :
        			pieceGeneree = new OPiece(new Coordonnees(2, 3), Couleur.ROUGE);
        			break;
        		case 1 :
	       			pieceGeneree = new IPiece(new Coordonnees(2, 3), Couleur.ORANGE);
	       			break;
        		case 2 :
	       			pieceGeneree = new TPiece(new Coordonnees(2, 3), Couleur.BLEU);
	       			break;
        		case 3 :
	       			pieceGeneree = new LPiece(new Coordonnees(2, 3), Couleur.VERT);
	       			break;
        		case 4 :
	       			pieceGeneree = new JPiece(new Coordonnees(2, 3), Couleur.JAUNE);
	       			break;
        		case 5 :
	       			pieceGeneree = new ZPiece(new Coordonnees(2, 3), Couleur.CYAN);
	       			break;
        		default :
        			pieceGeneree =  new SPiece(new Coordonnees(2, 3), Couleur.VIOLET);
        			break;
        	}
        	cyclic = (cyclic+1)%7;
        	return  pieceGeneree;
    		
    	}else if(mode==ALEATOIRE_COMPLET){
    		int type = rand.nextInt(7);
    		int couleur = rand.nextInt(7);
    		switch(type) { 
	    		case 0 :
	    			 pieceGeneree = new OPiece(new Coordonnees(2, 3), Couleur.values()[couleur]);
	    			break;
	    		case 1 :
	       			pieceGeneree = new IPiece(new Coordonnees(2, 3), Couleur.values()[couleur]);
	       			break;
	    		case 2 :
	       			pieceGeneree = new TPiece(new Coordonnees(2, 3), Couleur.values()[couleur]);
	       			break;
	    		case 3 :
	       			pieceGeneree = new LPiece(new Coordonnees(2, 3), Couleur.values()[couleur]);
	       			break;
	    		case 4 :
	       			pieceGeneree = new JPiece(new Coordonnees(2, 3), Couleur.values()[couleur]);
	       			break;
	    		case 5 :
	       			pieceGeneree = new ZPiece(new Coordonnees(2, 3), Couleur.values()[couleur]);
	       			break;
	    		default :
	    			pieceGeneree = new SPiece(new Coordonnees(2, 3), Couleur.values()[couleur]);
    			break;
    		}
    		return pieceGeneree; 
    	}
    	int type = rand.nextInt(7);
    	switch(type) { 
			case 0 :
				 pieceGeneree = new OPiece(new Coordonnees(2, 3), Couleur.ROUGE);
				break;
			case 1 :
	   			pieceGeneree = new IPiece(new Coordonnees(2, 3), Couleur.ORANGE);
	   			break;
			case 2 :
	   			pieceGeneree = new TPiece(new Coordonnees(2, 3), Couleur.BLEU);
	   			break;
			case 3 :
	   			pieceGeneree = new LPiece(new Coordonnees(2, 3), Couleur.VERT);
	   			break;
			case 4 :
	   			pieceGeneree = new JPiece(new Coordonnees(2, 3), Couleur.JAUNE);
	   			break;
			case 5 :
	   			pieceGeneree = new ZPiece(new Coordonnees(2, 3), Couleur.CYAN);
	   			break;
			default :
				pieceGeneree = new SPiece(new Coordonnees(2, 3), Couleur.VIOLET);
				break;
    	}
		return pieceGeneree;
    }
}