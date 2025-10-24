import gestionEleves.EleveECTS;
import gestionEleves.Eleve1A;
import gestionEleves.EleveMaster;
import java.util.ArrayList;

/**
 * Programme de test pour les classes EleveECTS, Eleve1A et EleveMaster (Question 4).
 * Teste le polymorphisme avec la méthode resultat().
 */
public class TestECTS {

    public static void main(String[] args) {
        System.out.println("--- Test des classes ECTS (Q4) ---\n");

        // 1. Création de la liste polymorphe de type EleveECTS
        ArrayList<EleveECTS> listeElevesECTS = new ArrayList<>();

        // 2. Création d'un Eleve1A avec moyenne >= 12 (doit obtenir 60 ECTS)
        Eleve1A marc = new Eleve1A("Marc_1A");
        marc.ajouterNote(15);
        marc.ajouterNote(12);
        listeElevesECTS.add(marc);

        // 3. Création d'un Eleve1A avec moyenne < 12 (doit obtenir 0 ECTS)
        Eleve1A sophie = new Eleve1A("Sophie_1A");
        sophie.ajouterNote(10);
        sophie.ajouterNote(11);
        listeElevesECTS.add(sophie);

        // 4. Création d'un EleveMaster (notes variées)
        EleveMaster paul = new EleveMaster("Paul_Master");
        paul.ajouterNote(12);  // >= 10 -> 6 crédits
        paul.ajouterNote(9);   // >= 8 et < 10 -> 3 crédits
        paul.ajouterNote(7);   // < 8 -> 0 crédit
        paul.ajouterNote(10);  // >= 10 -> 6 crédits
        listeElevesECTS.add(paul);

        // 5. Affichage des résultats via polymorphisme
        System.out.println("--- Liste des élèves et de leurs crédits ECTS ---");

        for (EleveECTS eleve : listeElevesECTS) {
            System.out.println(eleve);
            System.out.println("  -> Résultat ECTS: " + eleve.resultat());
        }

        System.out.println("\n--- Vérifications des résultats ---\n");

        // Marc_1A (Moyenne 13.50): Attendu 60 ECTS
        System.out.println(marc.getNom() + " ECTS: " + marc.resultat());

        // Sophie_1A (Moyenne 10.50): Attendu 0 ECTS
        System.out.println(sophie.getNom() + " ECTS: " + sophie.resultat());

        // Paul_Master (Notes 12, 9, 7, 10): Attendu 15 ECTS
        System.out.println(paul.getNom() + " ECTS: " + paul.resultat());
    }
}