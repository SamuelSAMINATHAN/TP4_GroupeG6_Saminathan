import java.util.ArrayList;

/**
 * Gère une collection d'objets Dessinable (Figures et Texte).
 * Démontre l'utilité de l'interface Dessinable.
 */
public class Graphique {

    // On utilise une ArrayList de l'interface Dessinable pour stocker tout type d'objet dessinable
    private ArrayList<Dessinable> elements;

    /**
     * Constructeur pour initialiser la liste des éléments.
     */
    public Graphique() {
        this.elements = new ArrayList<>();
    }

    /**
     * Ajoute un élément Dessinable (Figure, Carré, Rectangle ou Texte) au graphique.
     */
    public void ajouterElement(Dessinable element) {
        this.elements.add(element);
    }

    /**
     * Affiche tous les éléments du graphique, prouvant que l'interface
     * Dessinable permet de traiter figures et texte de manière uniforme.
     */
    public void afficherTout() {
        System.out.println("--- Affichage du Graphique (Utilisation du Polymorphisme Dessinable) ---");

        for (Dessinable element : this.elements) {
            // L'appel à dessiner() est polymorphique.
            // La méthode correcte (de Carre, Rectangle ou Texte) sera appelée à l'exécution.
            element.dessiner();
            System.out.println("------------------------------------------");
        }
    }
}