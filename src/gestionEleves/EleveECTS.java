package gestionEleves;

/**
 * Classe abstraite héritant de Eleve, ajoutant une méthode abstraite
 * pour calculer les crédits ECTS obtenus par l'élève.
 */
public abstract class EleveECTS extends Eleve {

    /**
     * Constructeur appelant celui de la classe mère Eleve.
     */
    public EleveECTS(String nom) {
        super(nom);
    }

    /**
     * Méthode abstraite qui doit être implémentée par les classes filles
     * pour calculer et retourner le nombre de crédits ECTS obtenus.
     * @return Le nombre de crédits ECTS.
     */
    public abstract int resultat();
}