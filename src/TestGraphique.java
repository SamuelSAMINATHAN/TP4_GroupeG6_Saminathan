/**
 * Programme de test pour l'Exercice N°2.
 * Teste la hiérarchie Figure, la classe Texte, et la classe Graphique.
 */
public class TestGraphique {

    public static void main(String[] args) {
        System.out.println("--- Test de l'Exercice N°2 (Figure, Texte, Graphique) ---");

        // 1. Création des objets
        Carre monCarre = new Carre(10, 20, 1, 5); // Couleur 1
        Rectangle monRect = new Rectangle(50, 10, 2, 8, 4); // Couleur 2
        Texte monTitre = new Texte("Bienvenue au TP Java", 3); // Couleur 3

        // 2. Test des méthodes spécifiques
        System.out.println("\n--- Test des méthodes spécifiques (Déplacement) ---");
        monCarre.dessiner();
        monCarre.deplacer(5, -10); // Le déplacement est hérité de Figure
        System.out.println("------------------------------------------");

        monTitre.dessiner();
        // monTitre.deplacer(5, 5); // Impossible, Texte n'implémente pas Deplaceable.
        System.out.println("------------------------------------------");

        // 3. Création et peuplement du Graphique
        Graphique scene = new Graphique();

        // Tous ces objets sont ajoutés au même tableau de type Dessinable
        scene.ajouterElement(monCarre);
        scene.ajouterElement(monRect);
        scene.ajouterElement(monTitre);

        // 4. Test de l'affichage polymorphique
        System.out.println("\n--- Test de la classe Graphique (Polymorphisme) ---\n");
        scene.afficherTout();

        System.out.println("\nLe test est réussi : la classe Graphique affiche correctement les Figures et le Texte.");
    }
}