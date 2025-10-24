/**
 * Classe de base abstraite pour tous les instruments de musique.
 */
public abstract class Instrument {

    protected String nom;
    protected double prixAchat;
    protected double prixVente;

    public Instrument(String nom, double prixAchat, double prixVente) {
        this.nom = nom;
        this.prixAchat = prixAchat;
        this.prixVente = prixVente;
    }

    /**
     * Fournit les informations de base de l'instrument.
     * Cette méthode est appelée par les classes filles pour l'héritage d'affichage.
     */
    protected String ficheTechniqueBase() {
        return String.format("--- %s ---\n", this.nom) +
                String.format("Prix Achat: %.2f€, Prix Vente: %.2f€", this.prixAchat, this.prixVente);
    }

    /**
     * Méthode abstraite qui doit être implémentée par chaque classe concrète
     * pour présenter toutes les caractéristiques de l'instrument. (Q2)
     */
    public abstract String ficheTechnique();

    // --- Getters (Nécessaires pour la classe Magasin) ---

    public String getNom() {
        return nom;
    }

    public double getPrixAchat() {
        return prixAchat;
    }

    public double getPrixVente() {
        return prixVente;
    }
}