import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

/**
 * Classe pour implémenter la loi exponentielle
 * Exercice 2 - TP Modélisation à événements discrets
 */
public class Exponential {
    private double lambda;
    private Random random;

    /**
     * Constructeur
     * @param lambda paramètre de la loi exponentielle (doit être > 0)
     */
    public Exponential(double lambda) {
        if (lambda <= 0) {
            throw new IllegalArgumentException("Lambda doit être strictement positif");
        }
        this.lambda = lambda;
        this.random = new Random();
    }

    /**
     * Calcule la valeur de x selon la formule : x = -ln(1-y)/lambda
     * @param y valeur entre 0 et 1 (loi uniforme)
     * @return valeur x suivant la loi exponentielle
     */
    public double compute(double y) {
        // Si y >= 1, on le ramène à 0.999 comme demandé dans le sujet
        if (y >= 1.0) {
            y = 0.999;
        }

        // Formule : x = -ln(1-y)/lambda
        return -Math.log(1 - y) / lambda;
    }

    /**
     * Génère des valeurs de x pour y variant de 0 à 1 par pas de 0.1
     * @return tableau de valeurs [y, x]
     */
    public double[][] generateCurve() {
        int nbPoints = 11; // de 0.0 à 1.0 par pas de 0.1
        double[][] data = new double[nbPoints][2];

        for (int i = 0; i < nbPoints; i++) {
            double y = i * 0.1;
            double x = compute(y);
            data[i][0] = y;
            data[i][1] = x;
        }

        return data;
    }

    /**
     * Génère un histogramme en tirant aléatoirement selon la loi uniforme
     * et en calculant l'exponentielle correspondante
     * @param nbSamples nombre d'échantillons à générer
     * @param maxValue valeur maximale pour l'histogramme
     * @return tableau des occurrences pour chaque valeur
     */
    public int[] generateHistogram(int nbSamples, int maxValue) {
        int[] histogram = new int[maxValue + 1];

        for (int i = 0; i < nbSamples; i++) {
            // Tirer un nombre aléatoire selon la loi uniforme [0,1)
            double y = random.nextDouble();

            // Calculer x selon la loi exponentielle
            double x = compute(y);

            // Multiplier par 10 et prendre la partie entière
            int value = (int) (x * 10);

            // Compter les occurrences si dans les limites
            if (value >= 0 && value <= maxValue) {
                histogram[value]++;
            }
        }

        return histogram;
    }

    /**
     * Sauvegarde les données de la courbe dans un fichier
     * @param filename nom du fichier
     * @throws IOException
     */
    public void saveCurveToFile(String filename) throws IOException {
        double[][] data = generateCurve();

        FileWriter writer = new FileWriter(filename);
        writer.write("# Loi exponentielle - lambda = " + lambda + "\n");
        writer.write("# y\tx\n");

        for (int i = 0; i < data.length; i++) {
            writer.write(String.format("%.1f\t%.6f\n", data[i][0], data[i][1]));
        }

        writer.close();
        System.out.println("Courbe sauvegardée dans " + filename);
    }

    /**
     * Sauvegarde l'histogramme dans un fichier
     * @param filename nom du fichier
     * @param nbSamples nombre d'échantillons
     * @param maxValue valeur maximale
     * @throws IOException
     */
    public void saveHistogramToFile(String filename, int nbSamples, int maxValue) throws IOException {
        int[] histogram = generateHistogram(nbSamples, maxValue);

        FileWriter writer = new FileWriter(filename);
        writer.write("# Histogramme loi exponentielle - lambda = " + lambda + "\n");
        writer.write("# Nombre d'échantillons : " + nbSamples + "\n");
        writer.write("# Valeur\tDensité\n");

        for (int i = 0; i <= maxValue; i++) {
            writer.write(i + "\t" + histogram[i] + "\n");
        }

        writer.close();
        System.out.println("Histogramme sauvegardé dans " + filename);
    }

    /**
     * Méthode principale pour tester la classe
     */
    public static void main(String[] args) {
        try {
            // Valeurs de lambda demandées dans le sujet
            double[] lambdaValues = {0.5, 1.0, 1.5};

            System.out.println("=== Génération des courbes exponentielles ===");

            // Générer les courbes pour chaque valeur de lambda
            for (double lambda : lambdaValues) {
                Exponential exp = new Exponential(lambda);

                // Sauvegarder la courbe
                String curveFilename = "exponential_curve_lambda_" +
                        String.format("%.1f", lambda).replace('.', '_') + ".dat";
                exp.saveCurveToFile(curveFilename);

                // Afficher quelques valeurs
                System.out.println("\nPour lambda = " + lambda + " :");
                System.out.println("y = 0.0 => x = " + exp.compute(0.0));
                System.out.println("y = 0.5 => x = " + exp.compute(0.5));
                System.out.println("y = 0.999 => x = " + exp.compute(0.999));
                System.out.println("y = 1.0 => x = " + exp.compute(1.0) + " (ramené à 0.999)");
            }

            System.out.println("\n=== Génération des histogrammes ===");

            // Générer les histogrammes
            int nbSamples = 100000; // Grand nombre d'échantillons
            int maxValue = 100;     // Valeur maximale pour l'histogramme

            for (double lambda : lambdaValues) {
                Exponential exp = new Exponential(lambda);

                String histoFilename = "exponential_histogram_lambda_" +
                        String.format("%.1f", lambda).replace('.', '_') + ".dat";
                exp.saveHistogramToFile(histoFilename, nbSamples, maxValue);
            }

            System.out.println("\n=== Génération terminée ===");
            System.out.println("\nRemarques :");
            System.out.println("- Pour y = 1.0, ln(1-y) = ln(0) tend vers -infini");
            System.out.println("- On ramène donc y à 0.999 pour éviter cette singularité");
            System.out.println("- La valeur maximale théorique est infinie, mais pratiquement limitée par y < 1");

            // Créer un fichier de script GnuPlot pour tracer les courbes
            createGnuplotScriptCurves(lambdaValues);

            // Créer un fichier de script GnuPlot pour tracer les histogrammes
            createGnuplotScriptHistograms(lambdaValues);

        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture des fichiers : " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Crée un script GnuPlot pour tracer les courbes
     */
    private static void createGnuplotScriptCurves(double[] lambdaValues) throws IOException {
        FileWriter writer = new FileWriter("plot_exponential_curves.gnu");

        writer.write("set terminal png size 800,600\n");
        writer.write("set output 'exponential_curves.png'\n");
        writer.write("set title 'Loi Exponentielle - Courbes pour différentes valeurs de lambda'\n");
        writer.write("set xlabel 'y'\n");
        writer.write("set ylabel 'x'\n");
        writer.write("set grid\n");
        writer.write("set key left top\n");
        writer.write("\nplot ");

        for (int i = 0; i < lambdaValues.length; i++) {
            String filename = "exponential_curve_lambda_" +
                    String.format("%.1f", lambdaValues[i]).replace('.', '_') + ".dat";
            writer.write("'" + filename + "' using 1:2 with linespoints title 'lambda = " +
                    lambdaValues[i] + "'");
            if (i < lambdaValues.length - 1) {
                writer.write(", ");
            }
        }

        writer.write("\n");
        writer.close();
        System.out.println("\nScript GnuPlot créé : plot_exponential_curves.gnu");
        System.out.println("Exécutez : gnuplot plot_exponential_curves.gnu");
    }

    /**
     * Crée un script GnuPlot pour tracer les histogrammes
     */
    private static void createGnuplotScriptHistograms(double[] lambdaValues) throws IOException {
        FileWriter writer = new FileWriter("plot_exponential_histograms.gnu");

        writer.write("set terminal png size 1200,800\n");
        writer.write("set output 'exponential_histograms.png'\n");
        writer.write("set multiplot layout 2,2\n");
        writer.write("set style fill solid 0.5\n");
        writer.write("set boxwidth 0.8\n");
        writer.write("set grid\n\n");

        // Histogrammes individuels
        for (int i = 0; i < lambdaValues.length; i++) {
            String filename = "exponential_histogram_lambda_" +
                    String.format("%.1f", lambdaValues[i]).replace('.', '_') + ".dat";

            writer.write("set title 'lambda = " + lambdaValues[i] + "'\n");
            writer.write("set xlabel 'Valeur de la loi exponentielle'\n");
            writer.write("set ylabel 'Densité'\n");
            writer.write("plot '" + filename + "' using 1:2 with boxes notitle\n\n");
        }

        // Histogramme comparatif
        writer.write("set title 'Comparaison des trois valeurs de lambda'\n");
        writer.write("set xlabel 'Valeur de la loi exponentielle'\n");
        writer.write("set ylabel 'Densité'\n");
        writer.write("set key right top\n");
        writer.write("plot ");

        for (int i = 0; i < lambdaValues.length; i++) {
            String filename = "exponential_histogram_lambda_" +
                    String.format("%.1f", lambdaValues[i]).replace('.', '_') + ".dat";
            writer.write("'" + filename + "' using 1:2 with lines lw 2 title 'lambda = " +
                    lambdaValues[i] + "'");
            if (i < lambdaValues.length - 1) {
                writer.write(", ");
            }
        }

        writer.write("\n\nunset multiplot\n");
        writer.close();
        System.out.println("Script GnuPlot créé : plot_exponential_histograms.gnu");
        System.out.println("Exécutez : gnuplot plot_exponential_histograms.gnu");
    }
}