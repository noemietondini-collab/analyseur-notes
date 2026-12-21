/** Calculs sur les notes ajoutées une par une. */
public class Statistiques {
    private double somme = 0;
    private int effectif = 0;

    public void ajouter(double note) {
        somme += note;
        effectif++;
    }

    public double moyenne() {
        return somme / effectif;
    }
}
