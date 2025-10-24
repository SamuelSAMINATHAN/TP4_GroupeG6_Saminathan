package gestionEleves;

import java.util.ArrayList;

/**
 * Modélise un élève de Master.
 * Implémente la méthode resultat() pour le calcul des crédits ECTS spécifiques.
 */
public class EleveMaster extends EleveECTS {

    /**
     * Constructeur appelant celui de la classe mère EleveECTS.
     */
    public EleveMaster(String nom) {
        super(nom);
    }

    /**
     * Calcule le nombre de crédits ECTS :
     * - 6 crédits pour chaque note >= 10.
     * - 3 crédits pour chaque note >= 8 et < 10.
     * @return Le nombre total de crédits ECTS.
     */
    @Override
    public int resultat() {
        int credits = 0;

        // Récupérer la liste des notes
        ArrayList<Integer> notes = this.getListeNotes();

        for (int note : notes) {
            if (note >= 10) {
                credits += 6;
            } else if (note >= 8) {
                credits += 3;
            }
            // Si la note est inférieure à 8, 0 crédit est ajouté
        }

        return credits;
    }

    /**
     * Redéfinition optionnelle de toString pour une meilleure description.
     */
    @Override
    public String toString() {
        return super.toString() + " [Master ECTS: " + resultat() + "]";
    }
}