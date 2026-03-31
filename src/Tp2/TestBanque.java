package Tp2;

public class TestBanque {

	public static void main(String[] args) {
		
		Banque MarocBank = new Banque("MarocBank", 1500);
		
		
		
		 CompteBancaire c1 = new CompteBancaire("Amine",  1000.0, 500.0);
	     CompteBancaire c2 = new CompteBancaire("Aya", 2000.0, 300.0);
	     CompteBancaire c3 = new CompteBancaire("Yasmine",    500.0, 200.0);

	     
	     MarocBank.ajouterCompte(c1);
	     MarocBank.ajouterCompte(c2);
	     MarocBank.ajouterCompte(c3);

	     c1.deposer(1000.0);
	     c1.retirer(500.0);
	     
	     c2.virementVers(c3, 300.0);
	     
	     System.out.println("tous les comptes : ");
	     MarocBank.afficherTous();
	     
	     
	     System.out.println("Solde c2 avec intérêts: "+c2.calculerSoldeAvecInterets());
	     c2.calculerSoldeAvecInterets();
	     System.out.println("Solde c2 avec bonus: " + c2.calculerSoldeAvecInterets(0.015));
	     c2.calculerSoldeAvecInterets(0.015);
	     
	     
	     System.out.println("Nombre total de comptes créés : " + CompteBancaire.getNbComptes());
	     System.out.println("Taux d'intérêt annuel : " + CompteBancaire.getTauxInteretAnnuel());	     
	}

}
