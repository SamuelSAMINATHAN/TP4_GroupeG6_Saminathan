/**
 * Modélise une Guitare Acoustique.
 * Implémente la fiche technique complète.
 */
public class GuitareAcoustique extends Guitare {

    private String gaucherDroitier; // "Gaucher" ou "Droitier"
    private int tirant; // 1 (léger) à 3 (fort)

    public GuitareAcoustique(String nom, double prixAchat, double prixVente, double longueur, double largeur, String gaucherDroitier, int tirant) {
        super(nom, prixAchat, prixVente, longueur, largeur);
        this.gaucherDroitier = gaucherDroitier;
        this.tirant = tirant;
    }

    /**
     * Implémentation de la méthode ficheTechnique() (Q2).
     * Inclut toutes les caractéristiques héritées et spécifiques.
     */
    @Override
    public String ficheTechnique() {
        return super.ficheTechniqueBase() +
                "\nType: Guitare Acoustique" +
                String.format("\nOrientation: %s, Tirant: %d/3", this.gaucherDroitier, this.tirant);
    }

    // --- Getters Spécifiques ---
    public String getGaucherDroitier() { return gaucherDroitier; }
    public int getTirant() { return tirant; }
}