/** Calculs sur les notes ajoutées une par une. */
public class Statistiques {
    private double somme = 0;
    private int effectif = 0;
    private double min = 20;
    private double max = 0;
    private int admis = 0;

    public void ajouter(double note) {
        somme += note;
        effectif++;
        min = Math.min(min, note);
        max = Math.max(max, note);
        if (note >= 10) {
            admis++;
        }
    }

    public double moyenne() {
        return somme / effectif;
    }

    public double minimum() {
        return min;
    }

    public double maximum() {
        return max;
    }

    public int nombreAdmis() {
        return admis;
    }

    public double tauxReussite() {
        return 100.0 * admis / effectif;
    }

    public String mention() {
        double moy = moyenne();
        if (moy >= 16) return "Tres bien";
        if (moy >= 14) return "Bien";
        if (moy >= 12) return "Assez bien";
        if (moy >= 10) return "Passable";
        return "Insuffisant";
    }
}
