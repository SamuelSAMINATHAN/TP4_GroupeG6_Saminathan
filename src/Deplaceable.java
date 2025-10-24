/**
 * Définit le contrat pour tout objet qui possède une position et peut être déplacé.
 */
public interface Deplaceable {

    /**
     * Déplace l'objet en ajoutant deltaX et deltaY à sa position actuelle.
     * @param deltaX Le déplacement sur l'axe des abscisses.
     * @param deltaY Le déplacement sur l'axe des ordonnées.
     */
    public void deplacer(int deltaX, int deltaY);
}