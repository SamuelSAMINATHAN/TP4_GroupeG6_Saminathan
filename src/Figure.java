/**
 * Classe de base pour toutes les figures géométriques.
 * Implémente les interfaces Dessinable et Deplaceable.
 */
public class Figure implements Dessinable, Deplaceable {

    protected int abscisse;
    protected int ordonnee;
    protected int couleur; // Couleur encodée par un entier

    /**
     * Constructeur pour initialiser la figure.
     */
    public Figure(int abscisse, int ordonnee, int couleur) {
        this.abscisse = abscisse;
        this.ordonnee = ordonnee;
        this.couleur = couleur;
    }

    // --- Implémentation de Deplaceable ---

    @Override
    public void deplacer(int deltaX, int deltaY) {
        this.abscisse += deltaX;
        this.ordonnee += deltaY;
        System.out.println("Figure déplacée. Nouvelle position : (" + abscisse + ", " + ordonnee + ")");
    }

    // --- Implémentation de Dessinable ---

    @Override
    public void dessiner() {
        System.out.println("Dessin d'une Figure de base.");
        System.out.println("  -> Position: (" + abscisse + ", " + ordonnee + ")");
        System.out.println("  -> Couleur: " + couleur);
    }

    // --- Getters ---

    public int getAbscisse() { return abscisse; }
    public int getOrdonnee() { return ordonnee; }
    public int getCouleur() { return couleur; }

    // Les setters ne sont pas demandés mais peuvent être ajoutés si besoin
}