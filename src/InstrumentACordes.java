/**
 * Classe abstraite pour les instruments à cordes (Pianos, Guitares).
 * Ajoute la notion de dimensions physiques.
 */
public abstract class InstrumentACordes extends Instrument {

    protected double longueur;
    protected double largeur;

    public InstrumentACordes(String nom, double prixAchat, double prixVente, double longueur, double largeur) {
        super(nom, prixAchat, prixVente);
        this.longueur = longueur;
        this.largeur = largeur;
    }

    /**
     * Écrase la méthode de base et ajoute les dimensions.
     * Appelée par les classes filles (Piano, Guitare, etc.).
     */
    protected String ficheTechniqueBase() {
        return super.ficheTechniqueBase() +
                String.format("\nCatégorie: Cordes, Longueur: %.2f m, Largeur: %.2f m", this.longueur, this.largeur);
    }
}