/**
 * Modélise un Carré, héritant des propriétés de Figure.
 */
public class Carre extends Figure {

    private int longueurCote;

    /**
     * Constructeur pour initialiser un Carré.
     */
    public Carre(int abscisse, int ordonnee, int couleur, int longueurCote) {
        super(abscisse, ordonnee, couleur);
        this.longueurCote = longueurCote;
    }

    // --- Redéfinition de Dessinable ---

    @Override
    public void dessiner() {
        System.out.println("Dessin d'un Carré.");
        System.out.println("  -> Position: (" + abscisse + ", " + ordonnee + "), Couleur: " + couleur);
        System.out.println("  -> Côté: " + longueurCote + ", Surface: " + (longueurCote * longueurCote));
    }

    // --- Getters et Setters spécifiques ---

    public int getLongueurCote() { return longueurCote; }
    public void setLongueurCote(int longueurCote) { this.longueurCote = longueurCote; }
}