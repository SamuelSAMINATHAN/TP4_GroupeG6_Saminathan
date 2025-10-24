import gestionEleves.Eleve;

/**
 * Programme de test pour la classe GroupeEleves (Question 3).
 * Teste le tri et la recherche du meilleur élève.
 */
public class TestGroupeEleves {

    public static void main(String[] args) {
        System.out.println("--- Test de la classe GroupeEleves (Q3) ---\n");

        // 1. Création d'un groupe et d'élèves
        GroupeEleves groupe = new GroupeEleves();

        Eleve alice = new Eleve("Alice");
        alice.ajouterNote(15);
        alice.ajouterNote(18); // Moyenne: 16.50

        Eleve bob = new Eleve("Bob");
        bob.ajouterNote(10);
        bob.ajouterNote(11); // Moyenne: 10.50

        Eleve charlie = new Eleve("Charlie");
        charlie.ajouterNote(19);
        charlie.ajouterNote(14);
        charlie.ajouterNote(13); // Moyenne: 15.33

        // 2. Ajout au groupe
        groupe.ajouterEleve(alice);
        groupe.ajouterEleve(bob);
        groupe.ajouterEleve(charlie);

        System.out.println("--- État initial du groupe (non trié) ---");
        System.out.println(groupe);

        // 3. Test de meilleurEleve
        Eleve meilleur = groupe.meilleurEleve();
        System.out.println("Meilleur élève du groupe (Collections.max) : " + meilleur + "\n");
        // Attendu : Alice (16.50)

        // 4. Test de trierEleves
        groupe.trierEleves();

        System.out.println("--- État du groupe après tri croissant (Collections.sort) ---");
        System.out.println(groupe);
        // Attendu : Bob (10.50), Charlie (15.33), Alice (16.50)
    }
}