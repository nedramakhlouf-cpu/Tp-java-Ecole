package ecole;
public class Etudiant extends Personne {
	private int matricule;
    private double[] notes;
    private int nbNotes;
    public Etudiant(String nom, String prenom,
                    String email, int matricule) {
        super(nom, prenom, email);
        this.matricule = matricule;
        this.notes = new double[10];
        this.nbNotes = 0; }
    
    public boolean ajouterNote(double note) {
        if (note < 0 || note > 20 || nbNotes == notes.length) {
            return false; }
        notes[nbNotes] = note;
        nbNotes++;
        return true;}
    public double calculerMoyenne() {
        if (nbNotes == 0) {
            return 0; }
        double somme = 0;
        for (int i = 0; i < nbNotes; i++) {
            somme += notes[i];  }
        return somme / nbNotes;   }
    @Override
    public String getRole() {
        return "Etudiant";}
    @Override
    public void afficherInfos() {
        super.afficherInfos();

        System.out.println("Matricule : " + this.matricule);
        System.out.printf("Moyenne : %.2f%n", calculerMoyenne());
    }
}

