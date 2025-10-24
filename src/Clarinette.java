/**
 * Modélise une Clarinette (Instrument à vent à anche simple).
 * Implémente la fiche technique complète.
 */
public class Clarinette extends InstrumentAVent {

    private String utilisation; // symphonique, de chambre, harmonique

    public Clarinette(String nom, double prixAchat, double prixVente, String utilisation) {
        super(nom, prixAchat, prixVente, "à anche simple");
        this.utilisation = utilisation;
    }

    /**
     * Implémentation de la méthode ficheTechnique() (Q2).
     * Inclut toutes les caractéristiques héritées et spécifiques.
     */
    @Override
    public String ficheTechnique() {
        return super.ficheTechniqueBase() +
                "\nType: Clarinette" +
                String.format("\nUtilisation adaptée: %s", this.utilisation);
    }

    // --- Getter Spécifique ---
    public String getUtilisation() { return utilisation; }
}