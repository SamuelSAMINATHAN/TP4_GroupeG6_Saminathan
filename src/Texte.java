/**
 * Modélise un élément de Texte coloré.
 * Implémente l'interface Dessinable.
 */
public class Texte implements Dessinable {

    private String texte;
    private int couleur;

    /**
     * Constructeur pour initialiser le Texte.
     */
    public Texte(String texte, int couleur) {
        this.texte = texte;
        this.couleur = couleur;
    }

    // --- Implémentation de Dessinable ---

    @Override
    public void dessiner() {
        System.out.println("Affichage du Texte.");
        System.out.println("  -> Contenu: \"" + texte + "\"");
        System.out.println("  -> Couleur: " + couleur);
    }

    // --- Getters et Setters ---

    public String getTexte() { return texte; }
    public int getCouleur() { return couleur; }

    public void setTexte(String texte) { this.texte = texte; }
    public void setCouleur(int couleur) { this.couleur = couleur; }
}