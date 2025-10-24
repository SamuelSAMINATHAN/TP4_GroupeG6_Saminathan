package gestionEleves;

import java.util.ArrayList;

/**
 * Modélise un élève avec un nom, une liste de notes, et une moyenne.
 * Implémente Comparable<Eleve> pour permettre la comparaison par moyenne.
 */
public class Eleve implements Comparable<Eleve> {

    private String nom;
    private ArrayList<Integer> listeNotes;
    private double moyenne;

    // Variables pour l'actualisation en temps constant (O(1))
    private int sommeNotes; // Somme totale des notes
    private int nombreNotes; // Nombre de notes

    /**
     * Constructeur pour initialiser le nom de l'élève.
     */
    public Eleve(String nom) {
        this.nom = nom;
        this.listeNotes = new ArrayList<>();
        this.moyenne = 0.0;
        this.sommeNotes = 0;
        this.nombreNotes = 0;
    }

    // --- Getters ---

    public String getNom() {
        return nom;
    }

    public ArrayList<Integer> getListeNotes() {
        // Retourne une copie ou l'objet lui-même (ici, l'objet lui-même pour la simplicité)
        return listeNotes;
    }

    public double getMoyenne() {
        return moyenne;
    }

    // --- Setters (Nom uniquement, les notes sont gérées par ajouterNote) ---

    public void setNom(String nom) {
        this.nom = nom;
    }

    // Le setter pour listeNotes n'est généralement pas implémenté
    // Le setter pour moyenne est géré en interne par ajouterNote

    // --- Méthodes Spécifiques ---

    /**
     * Ajoute une note à la liste, la normalise entre 0 et 20,
     * et actualise la moyenne en temps constant.
     * @param note La note brute à ajouter.
     */
    public void ajouterNote(int note) {
        int noteAIntroduire;

        if (note < 0) {
            noteAIntroduire = 0;
        } else if (note > 20) {
            noteAIntroduire = 20;
        } else {
            noteAIntroduire = note;
        }

        listeNotes.add(noteAIntroduire);

        // Actualisation en temps constant (O(1))
        sommeNotes += noteAIntroduire;
        nombreNotes++;

        // Le cas où nombreNotes est 0 est géré par l'initialisation et le fait qu'on incrémente avant le calcul
        this.moyenne = (double) sommeNotes / nombreNotes;
    }

    /**
     * Retourne une description de l'élève (par exemple : "Sophie (12.25)").
     */
    @Override
    public String toString() {
        // Formatte la moyenne à deux décimales
        return nom + " (" + String.format("%.2f", moyenne) + ")";
    }

    /**
     * Compare cet élève à un autre élève en fonction de leur moyenne.
     * Un ordre croissant est utilisé (moyenne plus petite est "inférieure").
     * @param autreEleve L'autre élève à comparer.
     * @return Une valeur négative, zéro ou positive.
     */
    @Override
    public int compareTo(Eleve autreEleve) {
        // On compare les moyennes
        // Utilisation de Double.compare pour gérer correctement les doubles
        return Double.compare(this.moyenne, autreEleve.moyenne);
    }
}