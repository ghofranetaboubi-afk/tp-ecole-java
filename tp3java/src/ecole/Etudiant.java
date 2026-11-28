package ecole;

public class Etudiant extends Personne {

    private static final int MAX_NOTES = 10;

    private String matricule;
    private double[] notes;
    private int nbNotes;

    public Etudiant(String nom, String prenom, String email, String matricule) {
        super(nom, prenom, email);
        this.matricule = matricule;
        this.notes = new double[MAX_NOTES];
        this.nbNotes = 0;
    }

    public String getMatricule() {
        return matricule;
    }

    public void ajouterNote(double note) {
        if (note < 0 || note > 20) {
            System.out.println("Note invalide : " + note);
        } else if (nbNotes >= MAX_NOTES) {
            System.out.println("Tableau de notes plein.");
        } else {
            notes[nbNotes] = note;
            nbNotes++;
        }
    }

    public double calculerMoyenne() {
        if (nbNotes == 0) {
            return 0;
        }
        double somme = 0;
        for (int i = 0; i < nbNotes; i++) {
            somme += notes[i];
        }
        return somme / nbNotes;
    }

    @Override
    public String getRole() {
        return "Étudiant";
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Matricule : " + matricule);
        System.out.printf("Moyenne   : %.2f / 20%n", calculerMoyenne());
    }
}
