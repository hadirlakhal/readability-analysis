package de.uni_passau.fim.se2.sa.readability.utils;

import de.uni_passau.fim.se2.sa.readability.features.FeatureMetric;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class Preprocess {

    /**
     * A value of 3.6 splits the Scalabrino Dataset into almost evenly balanced binary classes.
     */
    private static final double TRUTH_THRESHOLD = 3.6;

    /**
     * Traverses through each java snippet in the specified source directory and computes the specified list of feature metrics.
     * Each snippet is then saved together with its extracted feature values and the truth score as one row in the csv, resulting
     * in the scheme [File,NumberLines,TokenEntropy,HalsteadVolume,Truth].
     * <p>
     * The File column value corresponds to the respective file name.
     * All feature values are rounded to two decimal places.
     * The truth value corresponds to a String that is set to the value "Y" if the mean rater score of a given snippet is greater or equal
     * than the TRUTH_THRESHOLD. Otherwise, if the mean score is lower than the TRUTH_THRESHOLD the truth value String is set to "N".
     *
     * @param sourceDir      the directory containing java snippet (.jsnp) files.
     * @param truth          the ground truth csv file containing the human readability ratings of the code snippets.
     * @param csv            the builder for the csv.
     * @param featureMetrics the list of specified features via the cli.
     * @throws IOException if the source directory or the truth file does not exist.
     */
    // This method was implemented with the assistance of LLM.
    public static void collectCSVBody(Path sourceDir, File truth, StringBuilder csv, List<FeatureMetric> featureMetrics) throws IOException {
        // Step 1: Read the mean values from the last line of the truth file (meanValues[1] is for 1.jsnp, meanValues[2] for 2.jsnp, etc.)
        String[] meanValues = null;
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(truth))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("Mean")) {
                    meanValues = line.split(",");
                }
            }
        }
        if (meanValues == null) return;

        // Step 2: Get all .jsnp files and sort them numerically by filename
        File[] files = sourceDir.toFile().listFiles((dir, name) -> name.endsWith(".jsnp"));
        if (files == null) return;
        java.util.Arrays.sort(files, java.util.Comparator.comparingInt(f -> Integer.parseInt(f.getName().replace(".jsnp", ""))));

        // Step 3: For each snippet, compute and append CSV row
        for (File file : files) {
            String fileName = file.getName();
            String code = java.nio.file.Files.readString(file.toPath());

            // Compute features
            String[] featureValues = new String[featureMetrics.size()];
            for (int i = 0; i < featureMetrics.size(); i++) {
                double value = featureMetrics.get(i).computeMetric(code);
                featureValues[i] = String.format("%.2f", value);
            }

            // Get the mean value for this file (1.jsnp -> meanValues[1], 2.jsnp -> meanValues[2], etc.)
            int snippetIndex = Integer.parseInt(fileName.replace(".jsnp", ""));
            double meanScore = Double.parseDouble(meanValues[snippetIndex].trim());
            String truthValue = meanScore >= TRUTH_THRESHOLD ? "Y" : "N";

            // Write CSV row: File,NumberLines,TokenEntropy,HalsteadVolume,Truth (no trailing comma)
            csv.append(fileName).append(",");
            for (int i = 0; i < featureMetrics.size(); i++) {
                csv.append(featureValues[i]);
                if (i < featureMetrics.size() - 1) {
                    csv.append(",");
                }
            }
            csv.append(",").append(truthValue).append("\n");
        }
    }
}
