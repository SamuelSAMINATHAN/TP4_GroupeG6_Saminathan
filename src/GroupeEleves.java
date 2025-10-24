import gestionEleves.Eleve;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Gère un groupe d'élèves et fournit des méthodes pour trouver le meilleur
 * élève et pour trier la liste des élèves selon leur moyenne.
 */
public class GroupeEleves {

    private ArrayList<Eleve> listeEleves;

    /**
     * Constructeur pour initialiser la liste des élèves.
     */
    public GroupeEleves() {
        this.listeEleves = new ArrayList<>();
    }

    /**
     * Ajoute un élève au groupe.
     */
    public void ajouterEleve(Eleve e) {
        this.listeEleves.add(e);
    }

    // --- Méthodes Spécifiques (Question 3) ---

    /**
     * Retourne l'élève de meilleure moyenne de la liste.
     * Utilise Collections.max() qui repose sur la méthode compareTo de la classe Eleve.
     * @return L'élève ayant la plus haute moyenne, ou null si la liste est vide.
     */
    public Eleve meilleurEleve() {
        if (listeEleves.isEmpty()) {
            return null;
        }
        // Collections.max utilise compareTo(T o) pour trouver l'élément "le plus grand"
        return Collections.max(listeEleves);
    }

    /**
     * Trie la liste des élèves selon l'ordre croissant de leurs moyennes.
     * Utilise Collections.sort() qui repose sur la méthode compareTo de la classe Eleve.
     */
    public void trierEleves() {
        // Collections.sort utilise compareTo(T o) pour trier par ordre croissant
        Collections.sort(listeEleves);
    }

    /**
     * Retourne la liste des élèves sous forme de chaîne de caractères.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Groupe d'élèves :\n");
        for (Eleve eleve : listeEleves) {
            sb.append(" - ").append(eleve).append("\n");
        }
        return sb.toString();
    }
}