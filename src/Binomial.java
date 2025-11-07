import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Binomial {

    /**
     * Calcul récursif de la factorielle
     * Inconvénient: risque de StackOverflowError pour n élevé et inefficace (recalculs multiples)
     */
    public static long factorialRecursive(int n) {
        if (n < 0) throw new IllegalArgumentException("n doit être positif");
        if (n == 0 || n == 1) return 1;
        return n * factorialRecursive(n - 1);
    }

    /**
     * Calcul de la combinaison avec factorielles
     * Limites: overflow pour n > 20 environ (dépassement de capacité du type long)
     */
    public static double combinationFactorial(int n, int k) {
        if (k < 0 || k > n) return 0;
        if (k == 0 || k == n) return 1;

        return (double) factorialRecursive(n) /
                (factorialRecursive(k) * factorialRecursive(n - k));
    }

    /**
     * Calcul récursif de la combinaison selon l'équation (3)
     * Plus efficace et évite les problèmes d'overflow
     */
    public static double combinationRecursive(int n, int k) {
        if (k < 0 || k > n) return 0;
        if (k == 0 || k == n) return 1;

        return combinationRecursive(n - 1, k) + combinationRecursive(n - 1, k - 1);
    }

    /**
     * Calcul de la loi binomiale P(X = k)
     */
    public static double compute(int n, double p, int k) {
        if (p < 0 || p > 1) throw new IllegalArgumentException("p doit être entre 0 et 1");
        if (k < 0 || k > n) return 0;

        double q = 1 - p;
        double combination = combinationRecursive(n, k);

        return combination * Math.pow(p, k) * Math.pow(q, n - k);
    }

    /**
     * Génère t lignes pour k variant de 0 à t
     */
    public static double[][] generate(int n, double p, int t) {
        double[][] results = new double[t + 1][2];

        for (int k = 0; k <= t; k++) {
            results[k][0] = k;
            results[k][1] = compute(n, p, k);
        }

        return results;
    }

    /**
     * Enregistre les données dans un fichier
     */
    public static void saveToFile(double[][] data, String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (double[] row : data) {
                writer.printf("%.0f %.10f%n", row[0], row[1]);
            }
            System.out.println("Fichier " + filename + " créé avec succès");
        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture du fichier: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        int n = 20; // nombre d'épreuves
        int t = 20; // valeur maximale de k

        System.out.println("=== Génération des données pour la loi Binomiale ===");
        System.out.println("Paramètres: n = " + n + ", t = " + t);
        System.out.println();

        // Faire varier p de 0 à 1 par pas de 0.1
        for (double p = 0.0; p <= 1.0; p += 0.1) {
            String filename = String.format("binomial_p_%.1f.dat", p);
            double[][] data = generate(n, p, t);
            saveToFile(data, filename);
        }

        System.out.println();
        System.out.println("Tous les fichiers ont été générés.");
        System.out.println("Utilisez GnuPlot pour tracer les courbes:");
        System.out.println("gnuplot> plot 'binomial_p_0.5.dat' with linespoints");
    }
}