/**
 * Modélise un Piano Numérique.
 * Implémente la fiche technique complète.
 */
public class PianoNumerique extends Piano {

    private boolean toucherLourd;
    private int qualiteEchantillonnage; // 1 (basse) à 3 (haute)

    public PianoNumerique(String nom, double prixAchat, double prixVente, double longueur, double largeur, int nombreTouches, boolean toucherLourd, int qualiteEchantillonnage) {
        super(nom, prixAchat, prixVente, longueur, largeur, nombreTouches);
        this.toucherLourd = toucherLourd;
        this.qualiteEchantillonnage = qualiteEchantillonnage;
    }

    /**
     * Implémentation de la méthode ficheTechnique() (Q2).
     * Inclut toutes les caractéristiques héritées et spécifiques.
     */
    @Override
    public String ficheTechnique() {
        String toucher = this.toucherLourd ? "Oui" : "Non";

        return super.ficheTechniqueBase() +
                "\nType: Piano Numérique" +
                String.format("\nToucher Lourd: %s, Qualité Échantillonnage: %d/3", toucher, this.qualiteEchantillonnage);
    }

    // --- Getters Spécifiques ---
    public boolean isToucherLourd() { return toucherLourd; }
    public int getQualiteEchantillonnage() { return qualiteEchantillonnage; }
}