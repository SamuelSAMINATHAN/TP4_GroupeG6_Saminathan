/**
 * Modélise une Guitare Électrique.
 * Implémente la fiche technique complète.
 */
public class GuitareElectrique extends Guitare {

    private boolean avecAmplificateur;
    private boolean avecPedalesEffets;

    public GuitareElectrique(String nom, double prixAchat, double prixVente, double longueur, double largeur, boolean avecAmplificateur, boolean avecPedalesEffets) {
        super(nom, prixAchat, prixVente, longueur, largeur);
        this.avecAmplificateur = avecAmplificateur;
        this.avecPedalesEffets = avecPedalesEffets;
    }

    /**
     * Implémentation de la méthode ficheTechnique() (Q2).
     * Inclut toutes les caractéristiques héritées et spécifiques.
     */
    @Override
    public String ficheTechnique() {
        String ampli = this.avecAmplificateur ? "Oui" : "Non";
        String pedales = this.avecPedalesEffets ? "Oui" : "Non";

        return super.ficheTechniqueBase() +
                "\nType: Guitare Électrique" +
                String.format("\nAmplificateur inclus: %s, Pédales d'effets incluses: %s", ampli, pedales);
    }

    // --- Getters Spécifiques ---
    public boolean isAvecAmplificateur() { return avecAmplificateur; }
    public boolean isAvecPedalesEffets() { return avecPedalesEffets; }
}