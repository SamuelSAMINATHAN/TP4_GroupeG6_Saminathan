/**
 * Modélise un Rectangle, héritant des propriétés de Figure.
 */
public class Rectangle extends Figure {

    private int longueur1;
    private int longueur2;

    /**
     * Constructeur pour initialiser un Rectangle.
     */
    public Rectangle(int abscisse, int ordonnee, int couleur, int longueur1, int longueur2) {
        super(abscisse, ordonnee, couleur);
        this.longueur1 = longueur1;
        this.longueur2 = longueur2;
    }

    // --- Redéfinition de Dessinable ---

    @Override
    public void dessiner() {
        System.out.println("Dessin d'un Rectangle.");
        System.out.println("  -> Position: (" + abscisse + ", " + ordonnee + "), Couleur: " + couleur);
        System.out.println("  -> Dimensions: " + longueur1 + " x " + longueur2 + ", Surface: " + (longueur1 * longueur2));
    }

    // --- Getters et Setters spécifiques ---

    public int getLongueur1() { return longueur1; }
    public int getLongueur2() { return longueur2; }
    public void setLongueur1(int longueur1) { this.longueur1 = longueur1; }
    public void setLongueur2(int longueur2) { this.longueur2 = longueur2; }
}