package de.uni_passau.fim.se2.sa.readability.utils;

import de.uni_passau.fim.se2.sa.readability.features.FeatureMetric;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.*;
import java.nio.file.*;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class PreprocessTest {

    static class DummyFeature extends FeatureMetric {
        private final String id;
        private final double value;
        DummyFeature(String id, double value) { this.id = id; this.value = value; }
        @Override public double computeMetric(String codeSnippet) { return value; }
        @Override public String getIdentifier() { return id; }
    }

    private List<FeatureMetric> features;

    @BeforeEach
    void setUp() {
        features = Arrays.asList(
                new DummyFeature("NumberLines", 1.0),
                new DummyFeature("TokenEntropy", 2.0)
        );
        Locale.setDefault(Locale.ENGLISH);
    }

    @Test
    void basicFunctionality(@TempDir Path tempDir) throws IOException {
        Path snippet1 = tempDir.resolve("1.jsnp");
        Path snippet2 = tempDir.resolve("2.jsnp");
        Files.writeString(snippet1, "int a = 1;");
        Files.writeString(snippet2, "int b = 2;");

        File truthFile = tempDir.resolve("truth_scores.csv").toFile();
        try (PrintWriter pw = new PrintWriter(truthFile)) {
            pw.println("Rater,1,2");
            pw.println("Mean,4.0,3.0");
        }

        StringBuilder csv = new StringBuilder();
        Preprocess.collectCSVBody(tempDir, truthFile, csv, features);

        String[] lines = csv.toString().split("\n");
        assertEquals(2, lines.length);
        assertTrue(lines[0].startsWith("1.jsnp,1.00,2.00,"), "First line should start with 1.jsnp");
        assertTrue(lines[0].endsWith(",Y"), "First line should end with ,Y");
        assertTrue(lines[1].startsWith("2.jsnp,1.00,2.00,"), "Second line should start with 2.jsnp");
        assertTrue(lines[1].endsWith(",N"), "Second line should end with ,N");
    }

    @Test
    void thresholdBoundary(@TempDir Path tempDir) throws IOException {
        Path snippet1 = tempDir.resolve("1.jsnp");
        Files.writeString(snippet1, "int a = 1;");
        File truthFile = tempDir.resolve("truth_scores.csv").toFile();
        try (PrintWriter pw = new PrintWriter(truthFile)) {
            pw.println("Rater,1");
            pw.println("Mean,3.6");
        }
        StringBuilder csv = new StringBuilder();
        Preprocess.collectCSVBody(tempDir, truthFile, csv, features);
        String[] lines = csv.toString().split("\n");
        assertEquals(1, lines.length);
        assertTrue(lines[0].endsWith(",Y"), "Should be Y at threshold");
    }

    @Test
    void belowThreshold(@TempDir Path tempDir) throws IOException {
        Path snippet1 = tempDir.resolve("1.jsnp");
        Files.writeString(snippet1, "int a = 1;");
        File truthFile = tempDir.resolve("truth_scores.csv").toFile();
        try (PrintWriter pw = new PrintWriter(truthFile)) {
            pw.println("Rater,1");
            pw.println("Mean,3.5");
        }
        StringBuilder csv = new StringBuilder();
        Preprocess.collectCSVBody(tempDir, truthFile, csv, features);
        String[] lines = csv.toString().split("\n");
        assertEquals(1, lines.length);
        assertTrue(lines[0].endsWith(",N"), "Should be N below threshold");
    }

    @Test
    void aboveThreshold(@TempDir Path tempDir) throws IOException {
        Path snippet1 = tempDir.resolve("1.jsnp");
        Files.writeString(snippet1, "int a = 1;");
        File truthFile = tempDir.resolve("truth_scores.csv").toFile();
        try (PrintWriter pw = new PrintWriter(truthFile)) {
            pw.println("Rater,1");
            pw.println("Mean,4.1");
        }
        StringBuilder csv = new StringBuilder();
        Preprocess.collectCSVBody(tempDir, truthFile, csv, features);
        String[] lines = csv.toString().split("\n");
        assertEquals(1, lines.length);
        assertTrue(lines[0].endsWith(",Y"), "Should be Y above threshold");
    }

    @Test
    void meanExactlyAtThresholdIsY(@TempDir Path tempDir) throws IOException {
        Path snippet1 = tempDir.resolve("1.jsnp");
        Files.writeString(snippet1, "int a = 1;");
        File truthFile = tempDir.resolve("truth_scores.csv").toFile();
        try (PrintWriter pw = new PrintWriter(truthFile)) {
            pw.println("Rater,1");
            pw.println("Mean,3.6");
        }
        StringBuilder csv = new StringBuilder();
        Preprocess.collectCSVBody(tempDir, truthFile, csv, features);
        String[] lines = csv.toString().split("\n");
        assertEquals(1, lines.length);
        assertTrue(lines[0].endsWith(",Y"), "Should be Y when mean is exactly at threshold (3.6)");
    }

    @Test
    void emptyMetricsList(@TempDir Path tempDir) throws IOException {
        Path snippet1 = tempDir.resolve("1.jsnp");
        Files.writeString(snippet1, "int a = 1;");
        File truthFile = tempDir.resolve("truth_scores.csv").toFile();
        try (PrintWriter pw = new PrintWriter(truthFile)) {
            pw.println("Rater,1");
            pw.println("Mean,4.0");
        }
        StringBuilder csv = new StringBuilder();
        Preprocess.collectCSVBody(tempDir, truthFile, csv, Collections.emptyList());
        String[] lines = csv.toString().split("\n");
        assertEquals(1, lines.length);
        assertTrue(lines[0].startsWith("1.jsnp,"), "Should still output filename with no features");
    }

    @Test
    void precisionFormatting(@TempDir Path tempDir) throws IOException {
        List<FeatureMetric> customFeatures = Arrays.asList(
                new DummyFeature("TestFeature", 1.23456)
        );
        Path snippet1 = tempDir.resolve("1.jsnp");
        Files.writeString(snippet1, "int a = 1;");
        File truthFile = tempDir.resolve("truth_scores.csv").toFile();
        try (PrintWriter pw = new PrintWriter(truthFile)) {
            pw.println("Rater,1");
            pw.println("Mean,4.0");
        }
        StringBuilder csv = new StringBuilder();
        Preprocess.collectCSVBody(tempDir, truthFile, csv, customFeatures);
        String[] lines = csv.toString().split("\n");
        assertEquals(1, lines.length);
        assertTrue(lines[0].contains("1.23"), "Feature value should be formatted to two decimals");
    }

    @Test
    void complexTruthFileStructure(@TempDir Path tempDir) throws IOException {
        Path snippet1 = tempDir.resolve("1.jsnp");
        Files.writeString(snippet1, "int a = 1;");
        File truthFile = tempDir.resolve("truth_scores.csv").toFile();
        try (PrintWriter pw = new PrintWriter(truthFile)) {
            pw.println("Header,1");
            pw.println("Other,foo");
            pw.println("Mean,4.0");
            pw.println("Footer,bar");
        }
        StringBuilder csv = new StringBuilder();
        Preprocess.collectCSVBody(tempDir, truthFile, csv, features);
        String[] lines = csv.toString().split("\n");
        assertEquals(1, lines.length);
        assertTrue(lines[0].endsWith(",Y"), "Should still parse mean from complex truth file");
    }

    @Test
    void multipleMetricsNoHeaderStillWorks(@TempDir Path tempDir) throws IOException {
        Path snippet1 = tempDir.resolve("1.jsnp");
        Files.writeString(snippet1, "int a = 1;");
        File truthFile = tempDir.resolve("truth_scores.csv").toFile();
        try (PrintWriter pw = new PrintWriter(truthFile)) {
            pw.println("Mean,4.0");
        }
        List<FeatureMetric> customFeatures = Arrays.asList(
                new DummyFeature("A", 1.1),
                new DummyFeature("B", 2.2),
                new DummyFeature("C", 3.3)
        );
        StringBuilder csv = new StringBuilder();
        Preprocess.collectCSVBody(tempDir, truthFile, csv, customFeatures);
        String[] lines = csv.toString().split("\n");
        assertEquals(1, lines.length);
        assertTrue(lines[0].startsWith("1.jsnp,1.10,2.20,3.30,"), "Should output all metrics even without header");
    }

    
}
