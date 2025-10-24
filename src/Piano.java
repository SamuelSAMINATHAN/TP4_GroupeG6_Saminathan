/**
 * Classe abstraite pour tous les types de Pianos.
 * Ajoute l'attribut commun: nombre de touches.
 */
public abstract class Piano extends InstrumentACordes {

    protected int nombreTouches; // En général, 88

    public Piano(String nom, double prixAchat, double prixVente, double longueur, double largeur, int nombreTouches) {
        super(nom, prixAchat, prixVente, longueur, largeur);
        this.nombreTouches = nombreTouches;
    }

    /**
     * Surcharge la fiche technique de base pour ajouter les informations du Piano.
     */
    protected String ficheTechniqueBase() {
        return super.ficheTechniqueBase() +
                String.format("\nSous-catégorie: Piano, Touches: %d", this.nombreTouches);
    }
}