/**
 * Modélise un Piano à Queue.
 * Implémente la fiche technique complète.
 */
public class PianoQueue extends Piano {

    private String taille; // "4/4", "1/2", "1/4", ou "Crapaud"

    public PianoQueue(String nom, double prixAchat, double prixVente, double longueur, double largeur, int nombreTouches, String taille) {
        super(nom, prixAchat, prixVente, longueur, largeur, nombreTouches);
        this.taille = taille;
    }

    /**
     * Implémentation de la méthode ficheTechnique() (Q2).
     * Inclut toutes les caractéristiques héritées et spécifiques.
     */
    @Override
    public String ficheTechnique() {
        return super.ficheTechniqueBase() +
                String.format("\nType: Piano à Queue, Taille spécifique: %s", this.taille);
    }

    // --- Getter Spécifique ---
    public String getTaille() {
        return taille;
    }
}