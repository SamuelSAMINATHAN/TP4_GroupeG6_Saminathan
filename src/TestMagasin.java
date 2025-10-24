/**
 * Programme de test pour l'Exercice N°3, vérifiant la classe Magasin et la hiérarchie.
 */
public class TestMagasin {

    public static void main(String[] args) {
        System.out.println("--- Démarrage de la Gestion du Magasin d'Instruments (E3) ---\n");

        // 1. Création du Magasin (Q3)
        // Loyer fictif, Trésorerie initiale: 10000€
        Magasin monMagasin = new Magasin(500.0, 10000);
        System.out.printf("Magasin créé. Trésorerie initiale : %d€\n", monMagasin.getTresorerie());

        // 2. Création des Instruments (Utilisation des classes concrètes)
        PianoQueue pianoAQueue = new PianoQueue("Yamaha C7", 25000.0, 35000.0, 2.3, 1.5, 88, "4/4");
        GuitareElectrique guitareElec = new GuitareElectrique("Fender Strat", 800.0, 1200.0, 1.0, 0.4, true, false);
        Hautbois hautbois = new Hautbois("Marigaux 901", 6000.0, 8500.0, true, 4);
        Clarinette clarinette = new Clarinette("Buffet Crampon", 1500.0, 2200.0, "symphonique");

        // 3. Test Fiche Technique (Q2)
        System.out.println("\n--- Test des Fiches Techniques (Q2) ---");
        System.out.println(pianoAQueue.ficheTechnique());
        System.out.println(guitareElec.ficheTechnique());
        System.out.println(hautbois.ficheTechnique());

        // 4. Test Fournir (Achat de stock) (Q4)
        System.out.println("\n--- Test de la Méthode Fournir (Achat) (Q4) ---");

        // Achat réussi (dans la limite de la trésorerie)
        monMagasin.fournir(guitareElec, 10); // Coût: 800 * 10 = 8000€
        monMagasin.fournir(clarinette, 2);   // Coût: 1500 * 2 = 3000€

        // Achat échoué (Trésorerie insuffisante)
        monMagasin.fournir(pianoAQueue, 1); // Coût: 25000€ (Trésorerie restante: 10000-8000-3000 = -1000. L'achat doit être refusé)

        monMagasin.afficherStock();

        // 5. Test Vendre (Q5)
        System.out.println("\n--- Test de la Méthode Vendre (Q5) ---");

        // Vente réussie (stock disponible)
        monMagasin.vendre(guitareElec); // Gain: 1200€

        // Vente échouée (stock indisponible)
        monMagasin.vendre(hautbois);

        monMagasin.afficherStock();

        // Final
        System.out.printf("Trésorerie finale : %d€\n", monMagasin.getTresorerie());
    }
}