package Tp2;

public class CompteBancaire {

		private int numero;
	    private String titulaire;
	    private double solde;
	    private double decouvertAutorise;
	 
	    private static int nbComptes = 0;
	    private static double tauxInteret = 0.03;
	    private static int compteurNumero = 1000;

	    
	 public CompteBancaire() {
	        this.numero = ++compteurNumero;
	        this.titulaire = "Inconnu";
	        this.solde = 0.0;
	        this.decouvertAutorise = 0.0;
	        nbComptes++;
	    }
	    
	    
	 public CompteBancaire(String titulaire ,double soldeInitial ,double decouvertAutorise ) {
	    	
		 this.numero = ++compteurNumero;
		 setTitulaire(titulaire);
		 this.solde = soldeInitial ;
		 setDecouvertAutorise(decouvertAutorise);
		 nbComptes++ ; 
		 }
	 
	 
	 
	 
	 public String getTitulaire() { return titulaire; }
	 public void setTitulaire(String titulaire) {
	     if (titulaire == null || titulaire.trim().isEmpty()) {
	         System.out.println("Titulaire invalide.");
	     } else {
	         this.titulaire = titulaire;
	     }
	 }
	 public double getDecouvertAutorise() { return decouvertAutorise; }
	 public void setDecouvertAutorise(double d) {
	     if (d < 0) System.out.println("Découvert invalide.");
	     else this.decouvertAutorise = d;
	 }
	 
	 
	 
	 
	 
	 
	 
	 public  void afficher() {
		 System.out.println("numero du Compte #" + numero +
	                " Titulaire: " + titulaire +
	                " Solde: " + solde +
	                " Découvert: " + decouvertAutorise);
	    }
	 
	 public  void deposer(double montant) {
		  if (montant > 0) {
			  solde += montant ; 
			}
		  else {                            
	        System.out.println("Montant de dépôt invalide.");
	    }
	 }
	  
	 public  void retirer(double montant) {
		  if (montant > 0 && solde - montant >= -decouvertAutorise) {
			  solde -= montant ; 
			}
		  else { 
			System.out.println("Retrait refusé.");
			}
	 }
	  
	  
	 public  void virementVers(CompteBancaire autre, double montant){
		 if (montant > 0 && solde - montant >= -decouvertAutorise) {  
		        solde -= montant;
		        autre.solde += montant;
		        System.out.println("Virement effectué.");
		    } else {                                                       
		        System.out.println("Virement impossible : montant ou solde insuffisant.");
		    }
		  }
	  
	  
	  
	  
	 public double  calculerSoldeAvecInterets() {
		  return solde * (1 + tauxInteret);
		  }
	 public double  calculerSoldeAvecInterets(double bonus) {
		  return solde + (solde * (tauxInteret  + bonus));
		  }
	  
	  
	  
	  
	  
	  
	  static int getNbComptes(){
		  return nbComptes;
		  }
	  static double getTauxInteretAnnuel() {
		  return tauxInteret;
		  }
	  static  double setTauxInteretAnnuel(double taux){
		  return tauxInteret = taux;
		  }
	  
	  
	  
	 
	

}
