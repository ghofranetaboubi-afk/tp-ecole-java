package ecole;

import java.util.ArrayList;
import java.util.List;

public class Cours {

    private String intitule;
    private Enseignant responsable;
    private List<Etudiant> inscrits;

    public Cours(String intitule, Enseignant responsable) {
        this.intitule = intitule;
        this.responsable = responsable;
        this.inscrits = new ArrayList<>();
    }

    public String getIntitule() {
        return intitule;
    }

    public Enseignant getResponsable() {
        return responsable;
    }

    public List<Etudiant> getInscrits() {
        return inscrits;
    }

    public void inscrire(Etudiant etudiant) {
        if (!inscrits.contains(etudiant)) {
            inscrits.add(etudiant);
        }
    }

    public void afficherMeilleurEtudiant() {
        if (inscrits.isEmpty()) {
            System.out.println("Aucun étudiant inscrit au cours " + intitule + ".");
            return;
        }
        Etudiant meilleur = inscrits.get(0);
        for (Etudiant e : inscrits) {
            if (e.calculerMoyenne() > meilleur.calculerMoyenne()) {
                meilleur = e;
            }
        }
        System.out.println("Cours : " + intitule);
        System.out.println("Responsable : " + responsable.getPrenom() + " " + responsable.getNom());
        System.out.printf("Meilleur étudiant : %s %s (%.2f / 20)%n",
                meilleur.getPrenom(), meilleur.getNom(), meilleur.calculerMoyenne());
    }
}
