package ecole;
import java.util.ArrayList;
public class Cours {
    private String intitule;
    private Enseignant responsable;
    private ArrayList<Etudiant> etudiants;
    
    public Cours(String intitule, Enseignant responsable) {
        this.intitule = intitule;
        this.responsable = responsable;
        this.etudiants = new ArrayList<Etudiant>();}
    
    public void ajouterEtudiant(Etudiant e) {
        etudiants.add(e); }
    
    public void afficherMeilleurEtudiant() {
        if (etudiants.isEmpty()) {
            System.out.println("Aucun etudiant inscrit");
            return;
        }

        Etudiant meilleur = etudiants.get(0);

        for (Etudiant e : etudiants) {
            if (e.calculerMoyenne() > meilleur.calculerMoyenne()) {
                meilleur = e;
            }
        }

        System.out.println("Cours : " + intitule);
        System.out.println("Enseignant responsable : "
                           + responsable.getNom());
        System.out.println("Meilleur etudiant : " + meilleur.getNom());
        System.out.println("Moyenne : " + meilleur.calculerMoyenne());
    }
}
