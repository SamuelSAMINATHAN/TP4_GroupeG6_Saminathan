/**
 * Classe abstraite pour tous les types de Guitares.
 * Ajoute seulement un niveau dans la hiérarchie pour les spécialisations futures.
 */
public abstract class Guitare extends InstrumentACordes {

    public Guitare(String nom, double prixAchat, double prixVente, double longueur, double largeur) {
        super(nom, prixAchat, prixVente, longueur, largeur);
    }

    /**
     * Surcharge la fiche technique de base pour ajouter les informations de Guitare.
     */
    protected String ficheTechniqueBase() {
        return super.ficheTechniqueBase() +
                "\nSous-catégorie: Guitare";
    }
}