import java.util.HashMap;
import java.util.Map;

/**
 * Gère les stocks, la trésorerie et les transactions (achat/vente) du magasin.
 * Implémente les méthodes fournir et vendre (Q4 & Q5).
 */
public class Magasin {

    // Utilisation d'une Map pour stocker la quantité de chaque instrument spécifique
    // Clé: l'instance d'Instrument; Valeur: la quantité en stock.
    private Map<Instrument, Integer> stock;

    private double montantLoyer;
    private int tresorerie; // Trésorerie en euros (ici, int est utilisé comme demandé dans Q3)

    public Magasin(double montantLoyer, int tresorerieInitiale) {
        this.stock = new HashMap<>();
        this.montantLoyer = montantLoyer;
        this.tresorerie = tresorerieInitiale;
    }

    // --- Méthodes de Transaction (Q4 et Q5) ---

    /**
     * Permet d'acheter un stock d'instruments. (Q4)
     * La trésorerie diminue du prix d'achat * quantité.
     * @param instrument L'instrument à acheter.
     * @param quantite La quantité désirée.
     */
    public void fournir(Instrument instrument, int quantite) {
        if (quantite <= 0) {
            System.out.println("❌ ACHAT IMPOSSIBLE : La quantité doit être positive.");
            return;
        }

        double coutTotal = instrument.getPrixAchat() * quantite;

        if (this.tresorerie < coutTotal) {
            System.out.printf("❌ ACHAT ÉCHOUÉ : Trésorerie (%.2f€) insuffisante pour acheter %dx %s (Coût: %.2f€).\n",
                    (double)this.tresorerie, quantite, instrument.getNom(), coutTotal);
        } else {
            // Déduction de la trésorerie
            this.tresorerie -= (int) coutTotal; // Trésorerie reste un int

            // Mise à jour du stock
            int stockActuel = this.stock.getOrDefault(instrument, 0);
            this.stock.put(instrument, stockActuel + quantite);

            System.out.printf("✅ ACHAT RÉUSSI : %dx %s ajouté(s). Coût: %.2f€.\n",
                    quantite, instrument.getNom(), coutTotal);
            System.out.printf("   > Nouveau stock: %d, Nouvelle trésorerie: %d€\n",
                    (stockActuel + quantite), this.tresorerie);
        }
    }

    /**
     * Vend un instrument. (Q5)
     * Le stock diminue de 1, la trésorerie augmente du prix de vente.
     * @param instrument L'instrument à vendre.
     */
    public void vendre(Instrument instrument) {
        int stockActuel = this.stock.getOrDefault(instrument, 0);

        if (stockActuel <= 0) {
            System.out.printf("⚠️ VENTE ÉCHOUÉE : %s n'est pas en stock.\n", instrument.getNom());
        } else {
            // Augmentation de la trésorerie
            this.tresorerie += (int) instrument.getPrixVente(); // Trésorerie reste un int

            // Réduction du stock
            this.stock.put(instrument, stockActuel - 1);

            System.out.printf("💰 VENTE RÉUSSIE : %s vendu(e). Gain: %.2f€.\n",
                    instrument.getNom(), instrument.getPrixVente());
            System.out.printf("   > Stock restant: %d, Nouvelle trésorerie: %d€\n",
                    (stockActuel - 1), this.tresorerie);
        }
    }

    // --- Getters & Affichage (pour le test) ---

    public int getTresorerie() {
        return tresorerie;
    }

    public void afficherStock() {
        System.out.println("\n--- État actuel des Stocks ---");
        if (stock.isEmpty()) {
            System.out.println("Le magasin est vide.");
            return;
        }
        for (Map.Entry<Instrument, Integer> entry : stock.entrySet()) {
            System.out.printf("  > %s : %d unités\n", entry.getKey().getNom(), entry.getValue());
        }
        System.out.println("------------------------------");
    }
}