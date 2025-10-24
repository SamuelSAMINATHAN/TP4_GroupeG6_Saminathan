/**
 * Modélise une Flûte Traversière (Instrument à vent à biseau).
 * Implémente la fiche technique complète.
 */
public class FluteTraversiere extends InstrumentAVent {

    private boolean gereTrilles;
    private int qualiteAcoustique; // 1 à 5

    public FluteTraversiere(String nom, double prixAchat, double prixVente, boolean gereTrilles, int qualiteAcoustique) {
        super(nom, prixAchat, prixVente, "à biseau");
        this.gereTrilles = gereTrilles;
        this.qualiteAcoustique = qualiteAcoustique;
    }

    /**
     * Implémentation de la méthode ficheTechnique() (Q2).
     * Inclut toutes les caractéristiques héritées et spécifiques.
     */
    @Override
    public String ficheTechnique() {
        String trilles = this.gereTrilles ? "Oui" : "Non";

        return super.ficheTechniqueBase() +
                "\nType: Flûte Traversière" +
                String.format("\nGère les trilles: %s, Qualité Acoustique: %d/5", trilles, this.qualiteAcoustique);
    }

    // --- Getters Spécifiques ---
    public boolean isGereTrilles() { return gereTrilles; }
    public int getQualiteAcoustique() { return qualiteAcoustique; }
}