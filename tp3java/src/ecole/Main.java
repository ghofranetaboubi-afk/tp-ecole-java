package ecole;

public class Main {

    public static void main(String[] args) {
        Etudiant e1 = new Etudiant("Ben Ali", "Sami", "sami.benali@ecole.example", "ET001");
        e1.ajouterNote(14);
        e1.ajouterNote(12.5);
        e1.ajouterNote(16);

        Etudiant e2 = new Etudiant("Trabelsi", "Ines", "ines.trabelsi@ecole.example", "ET002");
        e2.ajouterNote(17);
        e2.ajouterNote(15.5);
        e2.ajouterNote(18);

        Enseignant p1 = new Enseignant("Gharbi", "Mounir", "mounir.gharbi@ecole.example", "Java", 18);
        Enseignant p2 = new Enseignant("Mansour", "Leila", "leila.mansour@ecole.example", "Bases de données", 15);

        // Polymorphisme : un même type déclaré, des objets différents
        Personne[] personnes = { e1, e2, p1, p2 };

        for (Personne p : personnes) {
            p.afficherInfos();
            System.out.println("------------------------------");
        }

        // Bonus
        Cours java = new Cours("Programmation Java", p1);
        java.inscrire(e1);
        java.inscrire(e2);
        java.afficherMeilleurEtudiant();
    }
}
