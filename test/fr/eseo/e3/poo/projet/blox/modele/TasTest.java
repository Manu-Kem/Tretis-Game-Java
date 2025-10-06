package fr.eseo.e3.poo.projet.blox.modele;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.util.Random;

public class TasTest {
	@Test
	public void testConstructeur1() {
		Puits puits = new Puits();
		Tas tas = new Tas(puits);
		assertTrue(tas.getPuits().equals(puits));
	}
	
	@Test
	public void testConstructeur2() { 
		Puits puits = new Puits();
		int nbElements = 16, nbLignes = 2;
		Tas tas = new Tas(puits, nbElements,nbLignes);
		assertTrue(tas.getPuits().equals(puits));
		assertTrue(tas.getElements().length == 20);
	}
	
	
	@Test
	public void testConstructeur3() {
		Puits puits = new Puits();
		int nbElements = 22;
		Tas tas = new Tas(puits, nbElements);
		assertTrue(tas.getPuits().equals(puits));
	}
	
	
}