import java.util.Scanner;

/** Saisie des notes au clavier et affichage des résultats. */
public class Main {
    private static final Scanner CLAVIER = new Scanner(System.in);

    public static void main(String[] args) {
        int n = lireNombreDeNotes();
        Statistiques s = new Statistiques();
        for (int i = 1; i <= n; i++) {
            s.ajouter(lireNote(i));
        }
        System.out.printf("Moyenne : %.2f%n", s.moyenne());
        System.out.printf("Note minimale : %.2f%n", s.minimum());
        System.out.printf("Note maximale : %.2f%n", s.maximum());
        System.out.printf("Notes >= 10 : %d%n", s.nombreAdmis());
        System.out.printf("Taux de reussite : %.1f %%%n", s.tauxReussite());
        System.out.println("Mention : " + s.mention());
    }

    /** Lit une ligne ; arrête proprement le programme si la saisie est fermée. */
    private static String lireLigne() {
        if (!CLAVIER.hasNextLine()) {
            System.out.println("Saisie interrompue.");
            System.exit(1);
        }
        return CLAVIER.nextLine().trim().replace(',', '.');
    }

    private static int lireNombreDeNotes() {
        while (true) {
            System.out.print("Combien de notes ? ");
            try {
                int n = Integer.parseInt(lireLigne());
                if (n >= 1 && n <= 1000) return n;
                System.out.println("Entrez un entier entre 1 et 1000.");
            } catch (NumberFormatException e) {
                System.out.println("Ce n'est pas un nombre entier.");
            }
        }
    }

    private static double lireNote(int numero) {
        while (true) {
            System.out.print("Note " + numero + " (sur 20) : ");
            try {
                double note = Double.parseDouble(lireLigne());
                if (note >= 0 && note <= 20) return note;
                System.out.println("Note invalide : elle doit etre entre 0 et 20.");
            } catch (NumberFormatException e) {
                System.out.println("Ce n'est pas un nombre.");
            }
        }
    }
}
