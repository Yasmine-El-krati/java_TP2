package Tp2;

public class Banque {

	 private String nom ;
	 private CompteBancaire[] comptes;
	 private int nbActuels; 
	 

	 public Banque(String nom , int capacitMax) {
	        this.nom = nom;
	        this.comptes = new CompteBancaire[capacitMax];
	        this.nbActuels = 0;
	        
	 }
	 
	 public  void  ajouterCompte(CompteBancaire c){
		 if (nbActuels < comptes.length) {
	         comptes[nbActuels++] = c;
	     } else {
	         System.out.println("Banque pleine");
	     }
	    }
	 
	 
	 public  void  afficherTous(){
		 System.out.println("les info du Comptes de " + nom + " "); 
	
		 if (nbActuels == 0) {
	            System.out.println("Aucun compte enregistré.");}
   
	     else {
	            for (int i = 0; i < nbActuels; i++) {
	                comptes[i].afficher();
	            }
	            
	    }
	 
	 }
	
	 
	 
	 
	 
}
