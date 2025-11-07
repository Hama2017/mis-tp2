import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

/**
 * Classe pour implémenter la loi de Poisson
 * Exercice 3 - TP Modélisation à événements discrets
 */
public class Poisson {
    private double lambda;
    private Random random;

    /**
     * Constructeur
     * @param lambda paramètre de la loi de Poisson (doit être > 0)
     */
    public Poisson(double lambda) {
        if (lambda <= 0) {
            throw new IllegalArgumentException("Lambda doit être strictement positif");
        }
        this.lambda = lambda;
        this.random = new Random();
    }

    /**
     * Calcule la factorielle de n
     * @param n nombre entier
     * @return n!
     */
    private double factorial(int n) {
        if (n <= 1) return 1;
        double result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    /**
     * Calcule la probabilité P(X = k) pour la loi de Poisson
     * Formule : P(X = k) = e^(-λ) * λ^k / k!
     * @param k nombre d'événements
     * @return probabilité
     */
    public double compute(int k) {
        return Math.exp(-lambda) * Math.pow(lambda, k) / factorial(k);
    }

    /**
     * Génère une valeur suivant la loi exponentielle
     * Formule : x = -ln(1-y)/λ
     * @return valeur suivant la loi exponentielle
     */
    private double generateExponential() {
        double y = random.nextDouble();
        // Si y >= 1, on le ramène à 0.999
        if (y >= 1.0) {
            y = 0.999;
        }
        return -Math.log(1 - y) / lambda;
    }

    /**
     * Génère les dates d'arrivées sur une période D
     * Les inter-arrivées suivent une loi exponentielle
     * @param D période de temps (durée totale)
     * @return liste des dates d'arrivées (approximées en entier)
     */
    public ArrayList<Integer> generateArrivalTimes(int D) {
        ArrayList<Integer> arrivalTimes = new ArrayList<>();
        double currentTime = 0.0;

        while (currentTime < D) {
            // Générer l'inter-arrivée suivant la loi exponentielle
            double interArrival = generateExponential();
            currentTime += interArrival;

            // Si on est encore dans la période D, on ajoute l'arrivée
            if (currentTime < D) {
                arrivalTimes.add((int) Math.round(currentTime));
            }
        }

        return arrivalTimes;
    }

    /**
     * Génère un histogramme des arrivées sur une période D
     * avec une certaine fiabilité statistique
     * @param D période de temps
     * @param reliability nombre de répétitions de l'expérience
     * @return histogramme des arrivées par unité de temps
     */
    public int[] generateArrivalHistogram(int D, int reliability) {
        int[] histogram = new int[D + 1];

        // Répéter l'expérience "reliability" fois
        for (int r = 0; r < reliability; r++) {
            ArrayList<Integer> arrivals = generateArrivalTimes(D);

            // Compter les arrivées pour chaque instant
            for (Integer arrivalTime : arrivals) {
                if (arrivalTime >= 0 && arrivalTime <= D) {
                    histogram[arrivalTime]++;
                }
            }
        }

        return histogram;
    }

    /**
     * Compte le nombre total d'arrivées sur plusieurs répétitions
     * @param D période de temps
     * @param reliability nombre de répétitions
     * @return tableau avec le nombre d'arrivées pour chaque répétition
     */
    public ArrayList<Integer> countArrivals(int D, int reliability) {
        ArrayList<Integer> counts = new ArrayList<>();

        for (int r = 0; r < reliability; r++) {
            ArrayList<Integer> arrivals = generateArrivalTimes(D);
            counts.add(arrivals.size());
        }

        return counts;
    }

    /**
     * Génère une courbe cumulée des arrivées
     * @param D période de temps
     * @return tableau [temps, nombre cumulé d'arrivées]
     */
    public int[][] generateCumulativeCurve(int D) {
        ArrayList<Integer> arrivals = generateArrivalTimes(D);
        int[][] curve = new int[arrivals.size()][2];

        for (int i = 0; i < arrivals.size(); i++) {
            curve[i][0] = arrivals.get(i);  // temps
            curve[i][1] = i + 1;             // nombre cumulé
        }

        return curve;
    }

    /**
     * Génère plusieurs courbes cumulées pour comparaison
     * @param D période de temps
     * @param nbCurves nombre de courbes à générer
     * @return liste des courbes
     */
    public ArrayList<int[][]> generateMultipleCumulativeCurves(int D, int nbCurves) {
        ArrayList<int[][]> curves = new ArrayList<>();

        for (int i = 0; i < nbCurves; i++) {
            curves.add(generateCumulativeCurve(D));
        }

        return curves;
    }

    /**
     * Sauvegarde les courbes cumulées dans un fichier
     * @param filename nom du fichier
     * @param D période de temps
     * @param reliability nombre de courbes
     * @throws IOException
     */
    public void saveCumulativeCurvesToFile(String filename, int D, int reliability) throws IOException {
        ArrayList<int[][]> curves = generateMultipleCumulativeCurves(D, reliability);

        FileWriter writer = new FileWriter(filename);
        writer.write("# Processus de Poisson - lambda = " + lambda + ", D = " + D + "\n");
        writer.write("# Fiabilité = " + reliability + " courbes\n");

        // Pour chaque courbe
        for (int c = 0; c < curves.size(); c++) {
            writer.write("\n# Courbe " + (c + 1) + "\n");
            int[][] curve = curves.get(c);

            // Point de départ
            writer.write("0\t0\n");

            // Points de la courbe
            for (int i = 0; i < curve.length; i++) {
                writer.write(curve[i][0] + "\t" + curve[i][1] + "\n");
            }

            // Point final
            if (curve.length > 0) {
                writer.write(D + "\t" + curve.length + "\n");
            }

            // Séparateur pour GnuPlot
            writer.write("\n\n");
        }

        writer.close();
        System.out.println("Courbes cumulées sauvegardées dans " + filename);
    }

    /**
     * Sauvegarde l'histogramme des arrivées dans un fichier
     * @param filename nom du fichier
     * @param D période de temps
     * @param reliability fiabilité statistique
     * @throws IOException
     */
    public void saveArrivalHistogramToFile(String filename, int D, int reliability) throws IOException {
        int[] histogram = generateArrivalHistogram(D, reliability);

        FileWriter writer = new FileWriter(filename);
        writer.write("# Histogramme des arrivées - Processus de Poisson\n");
        writer.write("# lambda = " + lambda + ", D = " + D + ", fiabilité = " + reliability + "\n");
        writer.write("# Temps\tNombre d'arrivées\n");

        for (int t = 0; t <= D; t++) {
            writer.write(t + "\t" + histogram[t] + "\n");
        }

        writer.close();
        System.out.println("Histogramme sauvegardé dans " + filename);
    }

    /**
     * Calcule les statistiques sur le nombre d'arrivées
     * @param D période de temps
     * @param reliability nombre de répétitions
     */
    public void printStatistics(int D, int reliability) {
        ArrayList<Integer> counts = countArrivals(D, reliability);

        // Calcul de la moyenne
        double sum = 0;
        for (Integer count : counts) {
            sum += count;
        }
        double mean = sum / reliability;

        // Calcul de la variance
        double sumSquaredDiff = 0;
        for (Integer count : counts) {
            sumSquaredDiff += Math.pow(count - mean, 2);
        }
        double variance = sumSquaredDiff / reliability;
        double stdDev = Math.sqrt(variance);

        // Valeurs min et max
        int min = counts.get(0);
        int max = counts.get(0);
        for (Integer count : counts) {
            if (count < min) min = count;
            if (count > max) max = count;
        }

        System.out.println("\n=== Statistiques pour lambda = " + lambda + ", D = " + D + " ===");
        System.out.println("Nombre de répétitions : " + reliability);
        System.out.println("Moyenne d'arrivées : " + String.format("%.2f", mean));
        System.out.println("Théorique (λ*D) : " + (lambda * D));
        System.out.println("Variance observée : " + String.format("%.2f", variance));
        System.out.println("Écart-type : " + String.format("%.2f", stdDev));
        System.out.println("Min : " + min + " arrivées");
        System.out.println("Max : " + max + " arrivées");
    }

    /**
     * Méthode principale pour tester la classe
     */
    public static void main(String[] args) {
        try {
            // Valeurs de lambda demandées dans le sujet
            double[] lambdaValues = {0.1, 0.5, 1.0, 1.5};
            int D = 1000;  // Période de temps

            System.out.println("=== Génération des processus de Poisson ===");
            System.out.println("Période D = " + D + "\n");

            // Générer les courbes avec fiabilité = 1 (une seule expérience)
            System.out.println("--- Fiabilité = 1 (expérience unique) ---");
            for (double lambda : lambdaValues) {
                Poisson poisson = new Poisson(lambda);

                String filename = "poisson_curves_lambda_" +
                        String.format("%.1f", lambda).replace('.', '_') +
                        "_reliability_1.dat";
                poisson.saveCumulativeCurvesToFile(filename, D, 1);

                // Afficher le nombre d'arrivées pour cette expérience
                ArrayList<Integer> arrivals = poisson.generateArrivalTimes(D);
                System.out.println("Lambda = " + lambda + " : " + arrivals.size() + " arrivées");
            }

            // Générer les courbes avec fiabilité élevée
            System.out.println("\n--- Fiabilité = 100000 (validation statistique) ---");
            int highReliability = 100000;
            for (double lambda : lambdaValues) {
                Poisson poisson = new Poisson(lambda);
                poisson.printStatistics(D, highReliability);
            }

            // Générer quelques courbes pour visualisation
            System.out.println("\n--- Génération de courbes multiples pour visualisation ---");
            for (double lambda : lambdaValues) {
                Poisson poisson = new Poisson(lambda);

                // Fiabilité = 1 (pour voir la variabilité)
                String filename1 = "poisson_curves_lambda_" +
                        String.format("%.1f", lambda).replace('.', '_') +
                        "_reliability_1_multi.dat";
                poisson.saveCumulativeCurvesToFile(filename1, D, 3);

                // Fiabilité = 100000 (courbe moyenne)
                String filename2 = "poisson_curves_lambda_" +
                        String.format("%.1f", lambda).replace('.', '_') +
                        "_reliability_100000.dat";
                poisson.saveCumulativeCurvesToFile(filename2, D, 1);
            }

            // Créer les scripts GnuPlot
            createGnuplotScripts(lambdaValues, D);

            System.out.println("\n=== Génération terminée ===");
            System.out.println("\nPour tracer les graphiques, exécutez :");
            System.out.println("  gnuplot plot_poisson_comparison.gnu");

        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture des fichiers : " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Crée les scripts GnuPlot pour visualiser les résultats
     */
    private static void createGnuplotScripts(double[] lambdaValues, int D) throws IOException {
        // Script pour comparer les différentes valeurs de lambda avec fiabilité = 1
        FileWriter writer1 = new FileWriter("plot_poisson_reliability_1.gnu");
        writer1.write("set terminal png size 1000,800\n");
        writer1.write("set output 'poisson_reliability_1.png'\n");
        writer1.write("set title 'Processus de Poisson - Fiabilité = 1 (expérience unique)'\n");
        writer1.write("set xlabel 'Temps (y)'\n");
        writer1.write("set ylabel 'Nombre cumulé d\\'arrivées (x)'\n");
        writer1.write("set grid\n");
        writer1.write("set key left top\n");
        writer1.write("\nplot ");

        for (int i = 0; i < lambdaValues.length; i++) {
            String filename = "poisson_curves_lambda_" +
                    String.format("%.1f", lambdaValues[i]).replace('.', '_') +
                    "_reliability_1.dat";
            writer1.write("'" + filename + "' using 1:2 with steps lw 2 title 'lambda = " +
                    lambdaValues[i] + "'");
            if (i < lambdaValues.length - 1) {
                writer1.write(", ");
            }
        }
        writer1.write("\n");
        writer1.close();

        // Script pour comparer différentes expériences avec lambda = 0.1
        FileWriter writer2 = new FileWriter("plot_poisson_variability.gnu");
        writer2.write("set terminal png size 1000,800\n");
        writer2.write("set output 'poisson_variability.png'\n");
        writer2.write("set title 'Variabilité du processus de Poisson (lambda = 0.1)'\n");
        writer2.write("set xlabel 'Temps (y)'\n");
        writer2.write("set ylabel 'Nombre cumulé d\\'arrivées (x)'\n");
        writer2.write("set grid\n");
        writer2.write("set key left top\n");
        writer2.write("\nplot ");

        String filename = "poisson_curves_lambda_0_1_reliability_1_multi.dat";
        writer2.write("'" + filename + "' index 0 using 1:2 with steps lw 2 title 'Expérience 1', ");
        writer2.write("'" + filename + "' index 1 using 1:2 with steps lw 2 title 'Expérience 2', ");
        writer2.write("'" + filename + "' index 2 using 1:2 with steps lw 2 title 'Expérience 3'\n");
        writer2.close();

        // Script pour comparaison complète
        FileWriter writer3 = new FileWriter("plot_poisson_comparison.gnu");
        writer3.write("set terminal png size 1600,1200\n");
        writer3.write("set output 'poisson_comparison.png'\n");
        writer3.write("set multiplot layout 2,2\n");
        writer3.write("set grid\n\n");

        for (int i = 0; i < lambdaValues.length; i++) {
            writer3.write("set title 'lambda = " + lambdaValues[i] + " - Comparaison fiabilites'\n");
            writer3.write("set xlabel 'Temps (y)'\n");
            writer3.write("set ylabel 'Nombre cumule d arrivees (x)'\n");
            writer3.write("set key left top\n");

            String file1 = "poisson_curves_lambda_" +
                    String.format("%.1f", lambdaValues[i]).replace('.', '_') +
                    "_reliability_1_multi.dat";
            String file2 = "poisson_curves_lambda_" +
                    String.format("%.1f", lambdaValues[i]).replace('.', '_') +
                    "_reliability_100000.dat";

            writer3.write("plot '" + file1 + "' index 0 using 1:2 with steps lw 1 title 'Fiabilité=1 (exp 1)', ");
            writer3.write("'" + file1 + "' index 1 using 1:2 with steps lw 1 title 'Fiabilité=1 (exp 2)', ");
            writer3.write("'" + file2 + "' using 1:2 with steps lw 3 title 'Fiabilité=100000'\n\n");
        }

        writer3.write("unset multiplot\n");
        writer3.close();

        System.out.println("\nScripts GnuPlot créés :");
        System.out.println("  - plot_poisson_reliability_1.gnu");
        System.out.println("  - plot_poisson_variability.gnu");
        System.out.println("  - plot_poisson_comparison.gnu");
    }
}