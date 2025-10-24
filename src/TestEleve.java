import gestionEleves.Eleve;

/**
 * Programme de test pour la classe Eleve (Questions 1 et 2).
 */
public class TestEleve {

    public static void main(String[] args) {
        System.out.println("--- Test de la classe Eleve (Q1) ---");

        // 1. Création et initialisation
        Eleve sophie = new Eleve("Sophie");
        System.out.println("Élève créé: " + sophie); // Test toString (Sophie (0.00))

        // 2. Ajout de notes (avec normalisation)
        sophie.ajouterNote(12);
        sophie.ajouterNote(15);
        sophie.ajouterNote(-5); // Doit être normalisée à 0
        sophie.ajouterNote(25); // Doit être normalisée à 20
        System.out.println("Après ajout de notes (12, 15, 0, 20): " + sophie);
        // (12+15+0+20)/4 = 47/4 = 11.75

        // 3. Test de l'actualisation en temps constant
        sophie.ajouterNote(10);
        System.out.println("Après ajout de note (10): " + sophie);
        // (47+10)/5 = 57/5 = 11.40 (Vérifie la mise à jour de la moyenne)

        System.out.println("\n--- Test de l'interface Comparable (Q2) ---");

        Eleve marc = new Eleve("Marc");
        marc.ajouterNote(15);
        marc.ajouterNote(18); // Moyenne: 16.50

        System.out.println(sophie);
        System.out.println(marc);

        // 4. Test de compareTo
        int comparaison1 = sophie.compareTo(marc);
        System.out.print("Comparaison Sophie (11.40) vs Marc (16.50): ");
        if (comparaison1 < 0) {
            System.out.println("Sophie est 'plus petite' (moyenne inférieure). Code: " + comparaison1);
        } else {
            System.out.println("Faux.");
        }

        Eleve paul = new Eleve("Paul");
        paul.ajouterNote(11);
        paul.ajouterNote(12); // Moyenne: 11.50

        int comparaison2 = paul.compareTo(sophie);
        System.out.print("Comparaison Paul (11.50) vs Sophie (11.40): ");
        if (comparaison2 > 0) {
            System.out.println("Paul est 'plus grand' (moyenne supérieure). Code: " + comparaison2);
        } else {
            System.out.println("Faux.");
        }
    }
}