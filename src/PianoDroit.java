/**
 * Modélise un Piano Droit.
 * Implémente la fiche technique complète.
 */
public class PianoDroit extends Piano {

    private boolean cordesCroisees; // true si cordes croisées, false si droites
    private boolean silencieux;     // true si doté d'un silencieux

    public PianoDroit(String nom, double prixAchat, double prixVente, double longueur, double largeur, int nombreTouches, boolean cordesCroisees, boolean silencieux) {
        super(nom, prixAchat, prixVente, longueur, largeur, nombreTouches);
        this.cordesCroisees = cordesCroisees;
        this.silencieux = silencieux;
    }

    /**
     * Implémentation de la méthode ficheTechnique() (Q2).
     * Inclut toutes les caractéristiques héritées et spécifiques.
     */
    @Override
    public String ficheTechnique() {
        String cordes = this.cordesCroisees ? "Croisées" : "Droites";
        String silence = this.silencieux ? "Oui" : "Non";

        return super.ficheTechniqueBase() +
                "\nType: Piano Droit" +
                String.format("\nCordes: %s, Silencieux: %s", cordes, silence);
    }

    // --- Getters Spécifiques ---
    public boolean isCordesCroisees() { return cordesCroisees; }
    public boolean isSilencieux() { return silencieux; }
}