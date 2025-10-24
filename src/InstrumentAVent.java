/**
 * Classe abstraite pour les instruments à vent.
 * Ajoute la notion de type d'embouchure.
 */
public abstract class InstrumentAVent extends Instrument {

    protected String type; // à biseau, à anche simple, à anche double

    public InstrumentAVent(String nom, double prixAchat, double prixVente, String type) {
        super(nom, prixAchat, prixVente);
        this.type = type;
    }

    /**
     * Écrase la méthode de base et ajoute le type de vent.
     * Appelée par les classes filles (Hautbois, Clarinette, Flute).
     */
    protected String ficheTechniqueBase() {
        return super.ficheTechniqueBase() +
                String.format("\nCatégorie: Vent, Type: %s", this.type);
    }
}