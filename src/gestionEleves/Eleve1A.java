package gestionEleves;

/**
 * Modélise un élève de 1ère année.
 * Implémente la méthode resultat() pour le calcul des crédits ECTS.
 */
public class Eleve1A extends EleveECTS {

    /**
     * Constructeur appelant celui de la classe mère EleveECTS.
     */
    public Eleve1A(String nom) {
        super(nom);
    }

    /**
     * Calcule le nombre de crédits ECTS :
     * - 60 si la moyenne est >= 12.0
     * - 0 sinon.
     * @return Le nombre de crédits ECTS (0 ou 60).
     */
    @Override
    public int resultat() {
        if (this.getMoyenne() >= 12.0) {
            return 60;
        } else {
            return 0;
        }
    }

    /**
     * Redéfinition optionnelle de toString pour une meilleure description.
     */
    @Override
    public String toString() {
        return super.toString() + " [1A ECTS: " + resultat() + "]";
    }
}