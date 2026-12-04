package ecole;
public class Main { 
	public static void main(String[] args){
		Etudiant e1 = new Etudiant("Nedra", "Amina", "nedra@gmail.com", 201);
	    Etudiant e2 = new Etudiant(  "amine", "hayet", "amine@gmail.com", 232 );
	        e1.ajouterNote(12);
	        e1.ajouterNote(14);
	        e1.ajouterNote(17);
            
	        e2.ajouterNote(14);
	        e2.ajouterNote(1);
	        e2.ajouterNote(10);
	        
	        Enseignant ens1 = new Enseignant(
	            "Mohamed", "samia", "samia@gmail.com",
	            "Java", 15);
	        Enseignant ens2 = new Enseignant(
	            "ameni", "Nadia", "ameni@gmail.com",
	            "Base de donnees", 17   );
	        Personne[] personnes = new Personne[4];
	        personnes[0] = e1; 
	        personnes[1] = e2;
	        personnes[2] = ens1;
	        personnes[3] = ens2;
	        for (int i = 0; i < personnes.length; i++) {
	            System.out.println("======================");
	            personnes[i].afficherInfos();
	        }
	        Cours c = new Cours("POO Java", ens1);

	        c.ajouterEtudiant(e1);
	        c.ajouterEtudiant(e2);

	        System.out.println("====================");
	        System.out.println("MEILLEUR ETUDIANT DU COURS");
	        c.afficherMeilleurEtudiant();}}


